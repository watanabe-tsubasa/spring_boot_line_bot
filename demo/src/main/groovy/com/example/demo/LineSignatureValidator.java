package com.example.demo;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class LineSignatureValidator {

    private static final String HMAC_SHA256 = "HmacSHA256";

    public static boolean validate(
            String channelSecret,
            String body,
            String signature
    ) {
        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec key =
                    new SecretKeySpec(channelSecret.getBytes(StandardCharsets.UTF_8), HMAC_SHA256);
            mac.init(key);

            byte[] rawHmac = mac.doFinal(body.getBytes(StandardCharsets.UTF_8));
            String calculated =
                    Base64.getEncoder().encodeToString(rawHmac);

            return calculated.equals(signature);
        } catch (Exception e) {
            return false;
        }
    }
}
