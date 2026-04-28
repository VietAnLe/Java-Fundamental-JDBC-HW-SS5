import java.util.Scanner;

public class BaiXuatSac1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String str = "";
        int choice;

        do {
            System.out.println("\n*********************** MENU ************************");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự thường, hoa, số, đặc biệt");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi");
            System.out.println("6. Thoát");
            System.out.println("*****************************************************");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập chuỗi: ");
                    str = sc.nextLine();
                    break;

                case 2:
                    int thuong = 0, hoa = 0, so = 0, dacBiet = 0;

                    for (int i = 0; i < str.length(); i++) {
                        char ch = str.charAt(i);

                        if (Character.isLowerCase(ch)) {
                            thuong++;
                        } else if (Character.isUpperCase(ch)) {
                            hoa++;
                        } else if (Character.isDigit(ch)) {
                            so++;
                        } else {
                            dacBiet++;
                        }
                    }

                    System.out.println("Chữ thường: " + thuong);
                    System.out.println("Chữ hoa: " + hoa);
                    System.out.println("Chữ số: " + so);
                    System.out.println("Ký tự đặc biệt: " + dacBiet);
                    break;

                case 3:
                    String daoNguoc = "";

                    for (int i = str.length() - 1; i >= 0; i--) {
                        daoNguoc += str.charAt(i);
                    }

                    System.out.println("Chuỗi đảo ngược: " + daoNguoc);
                    break;

                case 4:
                    String check = str.replaceAll("\\s+", "").toLowerCase();
                    String reverse = "";

                    for (int i = check.length() - 1; i >= 0; i--) {
                        reverse += check.charAt(i);
                    }

                    if (check.equals(reverse)) {
                        System.out.println("Đây là chuỗi Palindrome");
                    } else {
                        System.out.println("Đây không phải chuỗi Palindrome");
                    }
                    break;

                case 5:
                    str = str.trim().replaceAll("\\s+", " ");

                    if (str.length() > 0) {
                        str = Character.toUpperCase(str.charAt(0)) + str.substring(1);
                    }

                    System.out.println("Chuỗi sau khi chuẩn hóa: " + str);
                    break;

                case 6:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);

        sc.close();
    }
}
