public class BaiKha2 {
    public static void main(String[] args) {

        int n = 1000000;

        // String
        long start1 = System.currentTimeMillis();

        String str = "Hello";
        for (int i = 0; i < n; i++) {
            str += " World";
        }

        long end1 = System.currentTimeMillis();

        // StringBuilder
        long start2 = System.currentTimeMillis();

        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < n; i++) {
            sb.append(" World");
        }

        long end2 = System.currentTimeMillis();

        // StringBuffer
        long start3 = System.currentTimeMillis();

        StringBuffer sf = new StringBuffer("Hello");
        for (int i = 0; i < n; i++) {
            sf.append(" World");
        }

        long end3 = System.currentTimeMillis();

        // Kết quả
        System.out.println("Thời gian String: " + (end1 - start1) + " ms");
        System.out.println("Thời gian StringBuilder: " + (end2 - start2) + " ms");
        System.out.println("Thời gian StringBuffer: " + (end3 - start3) + " ms");

        /* Nhận xét
        - String chậm nhất vì mỗi lần nối tạo ra object mới
        - StringBuilder nhanh hơn vì thay đổi trực tiếp trên chuỗi
        - StringBuffer cũng giống StringBuilder nhưng có synchronized nên chậm hơn một chút
        - StringBuilder phù hợp khi xử lý chuỗi trong môi trường đơn luồng
        - StringBuffer phù hợp khi xử lý chuỗi trong môi trường đa luồng
        */
    }
}
