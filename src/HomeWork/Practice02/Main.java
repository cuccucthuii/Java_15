package HomeWork.Practice02;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SubjectManager<Subject> manager = new SubjectManager<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        int choice;

        do {
            System.out.println("\n===== SUBJECT MANAGEMENT =====");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học theo code");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học có tín chỉ > 3");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        manager.display();
                        break;

                    case 2:
                        Subject subject = new Subject();

                        System.out.print("Nhập code: ");
                        subject.setCode(scanner.nextLine());

                        System.out.print("Nhập tên môn học: ");
                        subject.setName(scanner.nextLine());

                        int credits;
                        try {
                            System.out.print("Nhập số tín chỉ: ");
                            credits = Integer.parseInt(scanner.nextLine());
                            if (credits < 0 || credits > 10) {
                                throw new InvalidCreditsException("Tín chỉ phải từ 0 đến 10!");
                            }
                            subject.setCredits(credits);
                        } catch (InvalidCreditsException e) {
                            System.out.println(e.getMessage());
                            break;
                        }

                        try {
                            System.out.print("Nhập ngày bắt đầu (yyyy-MM-dd): ");
                            LocalDate date = LocalDate.parse(scanner.nextLine(), formatter);
                            subject.setStartDate(date);
                        } catch (DateTimeParseException e) {
                            System.out.println(" Sai định dạng ngày!");
                            break;
                        }

                        manager.add(subject);
                        break;

                    case 3:
                        System.out.print("Nhập code cần xóa: ");
                        manager.deleteByCode(scanner.nextLine());
                        break;

                    case 4:
                        System.out.print("Nhập tên môn học cần tìm: ");
                        manager.searchByName(scanner.nextLine());
                        break;

                    case 5:
                        manager.filterByCredits();
                        break;

                    case 0:
                        System.out.println("Thoát chương trình!");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {
                System.out.println(" Vui lòng nhập số!");
                choice = -1;
            }

        } while (choice != 0);
    }
}
