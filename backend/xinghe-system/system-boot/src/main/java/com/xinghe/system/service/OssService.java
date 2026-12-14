package com.xinghe.system.service;

import com.xinghe.system.model.vo.FileInfoVO;
import org.springframework.web.multipart.MultipartFile;

/**
 * 对象存储服务接口层
 *
 * @since 3.0.0
 */
public interface OssService {

    /**
     * 上传文件
     * @param file 表单文件对象
     * @return 文件信息
     */
    FileInfoVO uploadFile(MultipartFile file);

    /**
     * 删除文件
     *
     * @param filePath 文件完整URL
     * @return 删除结果
     */
    boolean deleteFile(String filePath);

    /**
     * 上传用户头像
     *
     * <p>默认实现等同通用上传；本地存储实现可重写以支持按用户归档并限制历史头像数量。</p>
     *
     * @param file   头像文件
     * @param userId 用户ID
     * @return 文件信息
     */
    default FileInfoVO uploadAvatar(MultipartFile file, Long userId) {
        return uploadFile(file);
    }


}
