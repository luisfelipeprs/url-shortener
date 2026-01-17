package org.acme.utils;

public class Base62Encoder {
  private static final String BASE62 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";

  public static String encode(long number) {
    if (number == 0) {
      return String.valueOf(BASE62.charAt(0));
    }

    StringBuilder encoded = new StringBuilder();
    while (number > 0) {
      int remainder = (int) (number % 62);
      encoded.insert(0, BASE62.charAt(remainder));
      number = number / 62;
    }
    return encoded.toString();
  }

  public static long decode(String encodeString) {
    long decoded = 0;
    for (int i = 0; i < encodeString.length(); i++) {
      char c = encodeString.charAt(i);
      decoded = decoded * 62 + BASE62.indexOf(c);
    }

    return decoded;

  }
}
