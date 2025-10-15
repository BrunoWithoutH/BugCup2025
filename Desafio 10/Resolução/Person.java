package Desafio10;

import java.math.BigInteger;
import java.security.SecureRandom;

public class Person {

    private BigInteger privateKey;
    public BigInteger publicKey;
    private BigInteger sharedKey;
    public BigInteger p;

    public Person(BigInteger p, BigInteger g) {
        this.privateKey = new BigInteger(256, new SecureRandom());
        this.publicKey = g.modPow(privateKey, p);
    }

    public void generateSharedKey(BigInteger publicKey) {
        this.sharedKey = publicKey.modPow(privateKey, p);
    }

    public byte[] encrypt(String message) {
        byte[] messageBytes = message.getBytes();
        byte[] keyBytes = this.sharedKey.toByteArray();
        byte[] encryptedBytes = new byte[messageBytes.length];

        for (int i = 0; i < messageBytes.length; i++) {
            encryptedBytes[i] = (byte) (messageBytes[i] ^ keyBytes[i % keyBytes.length]);
        }
        return encryptedBytes;
    }

    public String decrypt(byte[] encryptedMessage) {
        byte[] keyBytes = this.sharedKey.toByteArray();
        byte[] decryptedBytes = new byte[encryptedMessage.length];

        for (int i = 0; i < encryptedMessage.length; i++) {
            decryptedBytes[i] = (byte) (encryptedMessage[i] ^ keyBytes[i % keyBytes.length]);
        }
        return new String(decryptedBytes);

    }
}
