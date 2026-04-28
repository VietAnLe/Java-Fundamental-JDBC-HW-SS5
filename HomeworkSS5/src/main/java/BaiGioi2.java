import java.util.Random;
import java.util.Scanner;

public class BaiGioi2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        // Chuỗi chứa các ký tự có thể dùng
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        System.out.print("Nhập độ dài chuỗi n: ");
        int n = sc.nextInt();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int index = rd.nextInt(chars.length()); // lấy vị trí ngẫu nhiên
            result.append(chars.charAt(index));     // thêm ký tự vào chuỗi
        }

        System.out.println("Chuỗi ngẫu nhiên: " + result);

        sc.close();
    }
}
