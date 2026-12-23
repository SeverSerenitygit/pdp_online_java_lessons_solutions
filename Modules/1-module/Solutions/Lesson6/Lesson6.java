package Lesson6;

public class Lesson6 {
    public static String combineAsABBA(String str1, String str2) {
        String firstPart = str1.concat(str2);
        String secondPart = str2.concat(str1);
        return firstPart + secondPart;
    }

    public static String firstTwoChar(String str) {
        if (str.length() < 2 || str.length() == 2) {
            return str;
        } else {
            return str.substring(0, 2);
        }
    }

    public static String firstTwoCharx3(String str) {
        if (str.length() < 2 || str.length() == 2) {
            return str+str+str;
        } else {
            String threeTimes = str.substring(0, 2);
            return threeTimes+threeTimes+threeTimes;
        }
    }

    public static boolean endsWithly(String str) {
        return str.endsWith("ly");
    }

    public static boolean isBobLike(String str) {
        String lowercased = str.toLowerCase();
        int first = lowercased.indexOf("b");
        int second = lowercased.indexOf("b", first + 1);
        if ( first != -1 && second != -1 ) {
            if (second == first + 2) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(combineAsABBA("Java", "Code"));
        System.out.println(firstTwoChar("H"));
        System.out.println(firstTwoCharx3("What"));
        System.out.println(endsWithly("flully"));
        System.out.println(isBobLike("abcbob"));
        System.out.println(isBobLike("b9b"));
        System.out.println(isBobLike("bac"));
    }
}