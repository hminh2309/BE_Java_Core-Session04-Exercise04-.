package vn.edu.rikkei.session04.ex04;
import java.util.Arrays;
import java.util.Scanner;
public class LibraryIsbnBinarySearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] isbnList = {101, 105, 110, 125, 140, 155, 170, 188, 195, 200};

        System.out.println("--- HỆ THỐNG TRA CỨU SÁCH ISBN THƯ VIỆN QUỐC GIA ---");
        System.out.println("Danh mục ISBN: " + Arrays.toString(isbnList));

        System.out.print("Nhập mã ISBN cần tra cứu: ");
        int targetIsbn = Integer.parseInt(scanner.nextLine());

        int left = 0;
        int right = isbnList.length - 1;
        int steps = 0;
        int foundIndex = -1;

        while (left <= right) {
            steps++;

            int mid = left + (right - left) / 2;

            if (isbnList[mid] == targetIsbn) {
                foundIndex = mid;
                break;
            } else if (isbnList[mid] < targetIsbn) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println("\n+--------------------------------------------------+");
        System.out.println("|           KẾT QUẢ TRA CỨU NHỊ PHÂN ISBN          |");
        System.out.println("+--------------------------------------------------+");

        System.out.printf("| %-20s %-27s|\n", "Mã ISBN tra cứu:", targetIsbn);

        if (foundIndex != -1) {
            System.out.printf("| %-20s %-27s|\n", "Trạng thái:", "TÌM THẤY TRÊN KỆ SÁCH");
            System.out.printf("| %-20s %-27s|\n", "Vị trí lưu trữ:", "Kệ số #" + foundIndex + " (Index " + foundIndex + ")");
        } else {
            System.out.printf("| %-20s %-27s|\n", "Trạng thái:", "KHÔNG TÌM THẤY");
            System.out.printf("| %-20s %-27s|\n", "Vị trí lưu trữ:", "Trống");
        }

        System.out.printf("| %-20s %-27s|\n", "Hiệu năng tìm kiếm:", "Hoàn thành sau " + steps + " bước chia đôi");
        System.out.println("+--------------------------------------------------+");

        scanner.close();
    }
}
