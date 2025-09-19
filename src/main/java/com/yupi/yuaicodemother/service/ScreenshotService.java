package com.yupi.yuaicodemother.service;

/**
 *  服务层。
 *
 * @author LQY
 */
public interface ScreenshotService {

    /**
     * 生成并上传截图。
     *
     * @param webUrl 网页地址
     * @return 截图的 URL
     */
    public String generateAndUploadScreenshot(String webUrl);
}
