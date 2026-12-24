package com.example;

import java.security.*;

public class QuantumSigner {
    public static String signAndVerify(String username) {
        try {
            // create a new ml-dsa-65 key pair for this demo
            KeyPair keys = KeyPairGenerator.getInstance("ML-DSA-65").generateKeyPair();
            // sign a login message that includes the username
            byte[] message = ("login:" + username).getBytes("UTF-8");

            Signature signer = Signature.getInstance("ML-DSA");
            signer.initSign(keys.getPrivate());
            signer.update(message);
            // sign the original message with the private key
            byte[] signature = signer.sign();

            // verify the original message with the public key
            signer.initVerify(keys.getPublic());
            signer.update(message);
            boolean original = signer.verify(signature);

            // change one byte to check that the signature rejects tampering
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
