import java.util.Scanner;

public class Bai03 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chuỗi thứ nhất: ");
        String s = sc.nextLine();
        System.out.print("Nhập chuỗi thứ hai: ");
        String t = sc.nextLine();

        if(isAnagram(s,t)){
            System.out.println("Hai chuỗi là anagram của nhau.");
        }
        else
            System.out.println("Hai chuỗi không phải là anagram của nhau");
    }

    public static boolean isAnagram(String s, String t) {
        if (s == null || t == null)
            return false;

        int[] dem = new int[256];
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c != ' ') {
                c = Character.toLowerCase(c);
                dem[c]++;
            }
        }

        for(int i = 0; i < t.length(); ++i) {
            char c = t.charAt(i);
            if (c != ' ') {
                c = Character.toLowerCase(c);
                dem[c]--;
            }
        }

        for (int i = 0; i < 256; ++i) {
            if (dem[i] != 0)
                return false;
        }

        return true;
    }
}
