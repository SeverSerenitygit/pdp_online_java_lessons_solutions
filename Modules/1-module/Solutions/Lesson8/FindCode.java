package Lesson8;

public class FindCode {
    public static int findCodePattern(String str) {
        int countOfCode = 0;
        char[] strChars = str.toCharArray();

        for (int i = 0; i < strChars.length; i++) {
            if (i <= strChars.length - 4) {
                if (strChars[i] == 'c' && strChars[i+1] == 'o' && strChars[i+3] == 'e') {
                    countOfCode++;
                }
            }
        }
        return countOfCode;
    }

    public static void main(String[] args) {
        int countOfCode = FindCode.findCodePattern("aaacodebbb");
        int countOfCode1 = FindCode.findCodePattern("codexxcode");
        int countOfCode2 = FindCode.findCodePattern("cozexxcope");
        System.out.println(countOfCode);
        System.out.println(countOfCode1);
        System.out.println(countOfCode2);
    }
}