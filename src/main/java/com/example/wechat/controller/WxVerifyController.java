package com.example.wechat.controller;

import com.example.wechat.util.WXBizMsgCrypt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 企业微信验证与消息回调控制层
 */
@RestController
@RequestMapping("/wx/verify") // 定义基础路径
public class WxVerifyController {

    // 从 application.properties 文件中注入配置
    @Value("${wechat.token}")
    private String token;

    @Value("${wechat.encodingAesKey}")
    private String encodingAesKey;

    @Value("${wechat.corpId}")
    private String corpId;

    /**
     * 处理企业微信的URL验证请求 (GET方法)
     * @param msg_signature 企业微信加密签名
     * @param timestamp 时间戳
     * @param nonce 随机数
     * @param echostr 加密的随机字符串
     * @return 解密后的echostr
     */
    @GetMapping("/url") // 路径为 /wx/verify/url
    public String verifyUrl(@RequestParam("msg_signature") String msg_signature,
                            @RequestParam("timestamp") String timestamp,
                            @RequestParam("nonce") String nonce,
                            @RequestParam("echostr") String echostr) {
        try {
            System.out.println("收到URL验证请求...");
            WXBizMsgCrypt wxcpt = new WXBizMsgCrypt(token, encodingAesKey, corpId);
            // 验证 URL
            String sReplyEchoStr = wxcpt.VerifyURL(msg_signature, timestamp, nonce, echostr);
            System.out.println("URL验证成功, 返回: " + sReplyEchoStr);
            return sReplyEchoStr;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("URL验证失败!");
            return "error";
        }
    }

    /**
     * 处理企业微信推送过来的消息 (POST方法)
     * @param msg_signature 签名
     * @param timestamp 时间戳
     * @param nonce 随机数
     * @param postData 加密的请求体
     * @return 固定返回 "success"
     */
    @PostMapping("/url") // 同样使用 /wx/verify/url 路径
    public String receiveMessage(@RequestParam("msg_signature") String msg_signature,
                                 @RequestParam("timestamp") String timestamp,
                                 @RequestParam("nonce") String nonce,
                                 @RequestBody String postData) {
        try {
            System.out.println("收到消息推送...");
            WXBizMsgCrypt wxcpt = new WXBizMsgCrypt(token, encodingAesKey, corpId);
            String decryptedMsg = wxcpt.DecryptMsg(msg_signature, timestamp, nonce, postData);
            System.out.println("解密后的消息: " + decryptedMsg);

            // 在这里添加您处理消息的业务逻辑
            // ...

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("消息处理失败!");
        }
        // 企业微信要求成功处理后返回 "success" 或空字符串
        return "success";
    }
}
