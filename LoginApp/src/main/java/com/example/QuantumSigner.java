package com.example;

import java.security.*;

public class QuantumSigner {
    public static String signAndVerify(String username) {
        try {
            KeyPair keys = KeyPairGenerator.getInstance("ML-DSA-65").generateKeyPair();
            byte[] message = ("login:" + username).getBytes("UTF-8");

            Signature signer = Signature.getInstance("ML-DSA");
            signer.initSign(keys.getPrivate());
            signer.update(message);
            byte[] signature = signer.sign();

            signer.initVerify(keys.getPublic());
            signer.update(message);
            boolean original = signer.verify(signature);

            message[0] ^= 1;
            signer.initVerify(keys.getPublic());
            signer.update(message);
            boolean tampered = signer.verify(signature);

            return "ML-DSA-65 signature: " + signature.length + " bytes, original valid: "
                    + original + ", tampered valid: " + tampered;
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }
}
