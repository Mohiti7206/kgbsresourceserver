//package com.example.OAuth20;
//
//import java.io.StringReader;
//import java.security.KeyFactory;
//import java.security.interfaces.RSAPrivateKey;
//import java.security.interfaces.RSAPublicKey;
//import java.security.spec.PKCS8EncodedKeySpec;
//import java.security.spec.X509EncodedKeySpec;
//import java.util.Base64;
//import java.util.stream.Collectors;
//
//public class PemUtils {
//
//    public static RSAPublicKey readPublicKey(String pem) throws Exception {
//        String publicKeyPEM = pem
//                .replace("-----BEGIN PUBLIC KEY-----", "")
//                .replace("-----END PUBLIC KEY-----", "")
//                .replaceAll("\\s", "");
//
//        byte[] encoded = Base64.getDecoder().decode(publicKeyPEM);
//        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(encoded);
//        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(keySpec);
//    }
//
//    public static RSAPrivateKey readPrivateKey(String pem) throws Exception {
//        String privateKeyPEM = pem
//                .replace("-----BEGIN PRIVATE KEY-----", "")
//                .replace("-----END PRIVATE KEY-----", "")
//                .replaceAll("\\s", "");
//
//        byte[] encoded = Base64.getDecoder().decode(privateKeyPEM);
//        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(encoded);
//        return (RSAPrivateKey) KeyFactory.getInstance("RSA").generatePrivate(keySpec);
//    }
//}
