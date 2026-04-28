import java.util.Scanner;

public class BaiKha1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập email từ bàn phím
        System.out.print("Nhập email: ");
        String email = sc.nextLine().trim();

        // Regex kiểm tra email
        String regex = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,6}$";

        // Kiểm tra hợp lệ
        if (email.matches(regex)) {
            System.out.println("Email hợp lệ");
        } else {
            System.out.println("Email không hợp lệ");
        }

        sc.close();
    }
}
