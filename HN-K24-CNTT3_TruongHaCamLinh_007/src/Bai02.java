import java.util.Scanner;

public class Bai02 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            Menu();
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    int[] a;
                    int n;
                    System.out.println("Nhập số phần tử của mảng: ");
                    n = sc.nextInt();
                    if (n <= 0) {
                        System.out.println("Số luong phần tử phải lớn hơn 0. Vui lòng nhập lại!");
                        continue;
                    }
                    a = new int[n];
                    System.out.println("Nhập các phần tử của mảng: ");
                    for (int i = 0; i < n; i++) {
                        a[i] = sc.nextInt();
                    }
                    System.out.println("Mảng sau khi loại bỏ phần tử trùng lặp: ");
                    int[] ketqua = loaiBoTrung(a);
                    for (int i = 0; i < ketqua.length; i++) {
                        System.out.print(ketqua[i] + " ");
                    }
                    System.out.println();
                    break;
                case 2:
                    System.out.println("Nhập số phần tử của mảng: ");
                    n = sc.nextInt();
                    if (n <= 0) {
                        System.out.println("Số luong phần tử phải lớn hơn 0. Vui lòng nhập lại!");
                        continue;
                    }
                    a = new int[n];
                    System.out.println("Nhập các phần tử của mảng: ");
                    for (int i = 0; i < n; i++) {
                        a[i] = sc.nextInt();
                    }
                    doanTangDaiNhat(a);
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
        System.out.println("1. Loại bỏ phần tử trùng lặp.");
        System.out.println("2. Tìm đoạn tăng liên tiếp dài nhất");
        System.out.println("0. Thoát.");
        System.out.print("Nhập lựa chọn: ");
    }

    public static int[] loaiBoTrung(int[] a) {
        int n = a.length;
        int[] temp = new int[n];
        int size = 0;

        for (int i = 0; i < n; ++i) {
            boolean trung = false;
            for (int j = 0; j < size; ++j) {
                if (a[i] == temp[j]) {
                    trung = true;
                    break;
                }
            }
            if (!trung) {
                temp[size] = a[i];
                size++;
            }
        }

        int[] ketqua = new int[size];
        for (int i = 0; i < size; ++i) {
            ketqua[i] = temp[i];
        }

        return ketqua;
    }

    public static void doanTangDaiNhat(int[] a) {
        int n = a.length;
        int maxLen = 1;
        int curLen = 1;
        int startIndex = 0;
        int maxStartIndex = 0;

        for (int i = 1; i < n; i++) {
            if (a[i] > a[i - 1]) {
                curLen++;
            } else {
                curLen = 1;
                startIndex = i;
            }
            if (curLen > maxLen) {
                maxLen = curLen;
                maxStartIndex = startIndex;
            }
        }
        System.out.println("Độ dài đoạn tăng liên tiếp dài nhất: " + maxLen);
        System.out.println("Đoạn tăng liên tiếp dài nhất: ");
        for (int i = maxStartIndex; i < maxStartIndex + maxLen; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
