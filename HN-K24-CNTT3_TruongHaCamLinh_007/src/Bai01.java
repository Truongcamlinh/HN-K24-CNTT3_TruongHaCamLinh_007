import java.util.Scanner;

public class Bai01 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            Menu();
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Nhập chuỗi: ");
                    String str = sc.nextLine();
                    if (str.isEmpty()) {
                        System.out.println("Lỗi nội dung bị bỏ trống.");
                        break;
                    }
                    String chuanHoaStr = chuanHoa(str);
                    System.out.println("Chuỗi sau khi chuẩn hoá: " + chuanHoaStr);
                    break;
                case 2:
                    System.out.print("Nhập chuỗi: ");
                    str = sc.nextLine();
                    if (str.isEmpty()) {
                        System.out.println("Lỗi nội dung bị bỏ trống.");
                        break;
                    }
                    if (kiemTraEmail(str)) {
                        System.out.println("Email hợp lệ.");
                    } else
                        System.out.println("Email không hợp lệ");
                    break;
                case 0:
                    System.out.println("Thoát chương trình...");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Yêu cầu nhập lại!");
                    break;
            }
        } while (choice != 0);
    }

    static void Menu() {
        System.out.println("----------------");
        System.out.println("1. Chuẩn hoá chuỗi.");
        System.out.println("2. Kiểm tra email");
        System.out.println("0. Thoát.");
        System.out.print("Nhập lựa chọn: ");
    }

    public static String chuanHoa(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        StringBuilder ketqua = new StringBuilder();
        boolean vietHoa = true;
        boolean khoangTrangTruoc = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                if (!khoangTrangTruoc && ketqua.length() > 0) {
                    ketqua.append(c);
                    khoangTrangTruoc = true;
                }
            } else {
                if (vietHoa) {
                    ketqua.append(Character.toUpperCase(c));
                    vietHoa = false;
                } else {
                    ketqua.append(Character.toLowerCase(c));
                }
                khoangTrangTruoc = false;
            }
            if (c == ' ') {
                vietHoa = true;
            }
        }
        if (ketqua.length() > 0 && ketqua.charAt(ketqua.length() - 1) != ' ') {
            ketqua.deleteCharAt(ketqua.length() - 1);
        }
        return ketqua.toString();
    }

    public static boolean kiemTraEmail(String s) {
        if (s == null || s.length() == 0) {
            return false;
        }
        int countAt = 0;
        int viTriAt = -1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ')
                return false;
            if (c == '@') {
                countAt++;
                viTriAt = i;
            }
        }

        if (countAt != 1)
            return false;

        if (viTriAt == 0 || viTriAt == s.length() - 1)
            return false;

        boolean coChamSauAt = false;
        for (int i = viTriAt + 1; i < s.length(); i++) {
            if (s.charAt(i) == '.') {
                coChamSauAt = true;
                if (i == s.length() - 1)
                    return false;
                break;
            }
        }

        if (viTriAt + 1 < s.length() && s.charAt(viTriAt + 1) == '.') {
            return false;
        }
        return coChamSauAt;
    }
}
