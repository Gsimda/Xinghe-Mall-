package com.xinghe.system.service.impl.oss;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.IdUtil;
import com.xinghe.system.model.vo.FileInfoVO;
import com.xinghe.system.service.OssService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;

/**
 * 本地磁盘存储服务
 *
 * <p>适用于无外部对象存储（阿里云OSS/MinIO）的本地演示环境，
 * 文件直接写入本地磁盘，并通过 /uploads/** 静态资源映射对外访问。</p>
 */
@Service
@ConditionalOnProperty(value = "oss.type", havingValue = "local")
@ConfigurationProperties(prefix = "oss.local")
@RequiredArgsConstructor
@Data
public class LocalOssService implements OssService {

    /**
     * 本地存储根目录，如 D:/env/uploads
     */
    private String path;

    /**
     * 访问域名前缀，如 http://localhost:8800/uploads
     */
    private String domain;

    /**
     * 每个用户最多保留的历史头像数量，默认 3
     */
    private Integer avatarMaxCount = 3;

    @Override
    public FileInfoVO uploadFile(MultipartFile file) {
        String suffix = FileUtil.getSuffix(file.getOriginalFilename());
        String uuid = IdUtil.simpleUUID();
        String dateDir = DateUtil.format(LocalDateTime.now(), "yyyyMMdd");
        String fileName = dateDir + "/" + uuid + "." + suffix;

        try {
            File dir = new File(path, dateDir);
            if (!dir.exists() && !dir.mkdirs()) {
                throw new RuntimeException("创建上传目录失败");
            }
            File dest = new File(path, fileName);
            file.transferTo(dest);
        } catch (Exception e) {
            throw new RuntimeException("文件上传失败");
        }

        String fileUrl = domain + "/" + fileName;
        FileInfoVO fileInfo = new FileInfoVO();
        fileInfo.setName(fileName);
        fileInfo.setUrl(fileUrl);
        return fileInfo;
    }

    @Override
    public boolean deleteFile(String filePath) {
        Assert.notBlank(filePath, "删除文件路径不能为空");
        String prefix = domain + "/";
        if (!filePath.startsWith(prefix)) {
            return false;
        }
        String fileName = filePath.substring(prefix.length());
        File file = new File(path, fileName);
        return file.exists() && file.delete();
    }

    /**
     * 上传用户头像：按用户归档到 avatar/{userId}/ 目录，并限制每个用户最多保留的历史头像数量
     * （由配置项 avatar-max-count 控制，默认 3），超出部分按修改时间从旧到新自动删除。
     */
    @Override
    public FileInfoVO uploadAvatar(MultipartFile file, Long userId) {
        String suffix = FileUtil.getSuffix(file.getOriginalFilename());
        String uuid = IdUtil.simpleUUID();
        String timestamp = DateUtil.format(LocalDateTime.now(), "yyyyMMddHHmmssSSS");
        String fileName = "avatar/" + userId + "/" + timestamp + "_" + uuid + "." + suffix;

        try {
            File dir = new File(path, "avatar/" + userId);
            if (!dir.exists() && !dir.mkdirs()) {
                throw new RuntimeException("创建头像目录失败");
            }
            File dest = new File(path, fileName);
            file.transferTo(dest);

            // 清理历史头像：每个用户最多保留 avatarMaxCount 张
            cleanupAvatarHistory(dir, dest);
        } catch (Exception e) {
            throw new RuntimeException("头像上传失败");
        }

        String fileUrl = domain + "/" + fileName;
        FileInfoVO fileInfo = new FileInfoVO();
        fileInfo.setName(fileName);
        fileInfo.setUrl(fileUrl);
        return fileInfo;
    }

    /**
     * 清理用户历史头像：按最后修改时间排序，仅保留最新 avatarMaxCount 张，删除更早的文件。
     *
     * @param dir      头像目录
     * @param keepFile 刚上传需保留的文件
     */
    private void cleanupAvatarHistory(File dir, File keepFile) {
        int maxCount = avatarMaxCount != null && avatarMaxCount > 0 ? avatarMaxCount : 3;
        File[] files = dir.listFiles(File::isFile);
        if (files == null || files.length <= maxCount) {
            return;
        }
        // 按最后修改时间升序（旧的在前）
        Arrays.sort(files, Comparator.comparingLong(File::lastModified));
        int deleteCount = files.length - maxCount;
        for (int i = 0; i < deleteCount; i++) {
            File target = files[i];
            if (!target.equals(keepFile) && target.exists()) {
                target.delete();
            }
        }
    }
}
