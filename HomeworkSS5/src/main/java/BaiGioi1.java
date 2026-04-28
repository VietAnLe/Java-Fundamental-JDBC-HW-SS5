import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaiGioi1 {
    public static void main(String[] args) {

        Pattern pat;
        Matcher mat;

        pat = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%]).{8,}$");

        String password;
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap vao mat khau can kiem tra: ");
        password = sc.nextLine();

        mat = pat.matcher(password);

        if (mat.find()) {
            System.out.println("Mat khau hop le");
        } else {
            System.out.println("Mat khau khong hop le!");
        }

        sc.close();
    }
}
