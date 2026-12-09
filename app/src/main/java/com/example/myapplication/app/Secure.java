package com.example.myapplication.app;

import java.security.SecureRandom;
import java.util.Base64;

public class Secure {
    SecureRandom secureRandom = new SecureRandom();
    public String GetId(Integer length) {
        byte[] bytes = new byte[length];
        secureRandom.nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }
}
