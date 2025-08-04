// 文件: src/main/java/com/example/wechat/util/PKCS7Encoder.java
package com.example.wechat.util;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

class PKCS7Encoder {
    // ... (此处省略和您提供的一样的代码)
    static Charset CHARSET = StandardCharsets.UTF_8;
    static int BLOCK_SIZE = 32;
    static byte[] encode(int count) {
        int amountToPad = BLOCK_SIZE - (count % BLOCK_SIZE);
        if (amountToPad == 0) {
            amountToPad = BLOCK_SIZE;
        }
        char padChr = chr(amountToPad);
        String tmp = "";
        for (int index = 0; index < amountToPad; index++) {
            tmp += padChr;
        }
        return tmp.getBytes(CHARSET);
    }
    static byte[] decode(byte[] decrypted) {
        int pad = (int) decrypted[decrypted.length - 1];
        if (pad < 1 || pad > 32) {
            pad = 0;
        }
        return Arrays.copyOfRange(decrypted, 0, decrypted.length - pad);
    }
    static char chr(int a) {
        byte target = (byte) (a & 0xFF);
        return (char) target;
    }
}