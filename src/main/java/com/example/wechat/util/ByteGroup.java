// 文件: src/main/java/com/example/wechat/util/ByteGroup.java
package com.example.wechat.util;

import java.util.ArrayList;

class ByteGroup {
    public static PKCS7Encoder PKCS7Encoder;
    // ... (此处省略和您提供的一样的代码)
    ArrayList<Byte> byteContainer = new ArrayList<Byte>();
    public byte[] toBytes() {
        byte[] bytes = new byte[byteContainer.size()];
        for (int i = 0; i < byteContainer.size(); i++) {
            bytes[i] = byteContainer.get(i);
        }
        return bytes;
    }
    public ByteGroup addBytes(byte[] bytes) {
        for (byte b : bytes) {
            byteContainer.add(b);
        }
        return this;
    }
    public int size() {
        return byteContainer.size();
    }
}