package lab02.zadanie5;

public class TextCipher {
    public String encryptCaesar(String text, int shift) {
        StringBuilder result = new StringBuilder();
        int normalizedShift = ((shift % 26) + 26) % 26;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                char shifted = (char) ('a' + (ch - 'a' + normalizedShift) % 26);
                result.append(shifted);
            } else if (ch >= 'A' && ch <= 'Z') {
                char shifted = (char) ('A' + (ch - 'A' + normalizedShift) % 26);
                result.append(shifted);
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }

    public String encryptRot13(String text) {
        return encryptCaesar(text, 13);
    }
}
