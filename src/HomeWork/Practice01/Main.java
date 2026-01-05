package HomeWork.Practice01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            MovieManagement<Movie> manager = new MovieManagement<>();
            int choice;

            do {
                System.out.println("\n===== MOVIE MANAGEMENT =====");
                System.out.println("1. Thêm phim mới");
                System.out.println("2. Xóa phim");
                System.out.println("3. Hiển thị danh sách phim");
                System.out.println("4. Sửa phim");
                System.out.println("5. Tìm kiếm phim theo tên");
                System.out.println("6. Lọc phim theo rating");
                System.out.println("0. Thoát");
                System.out.print("Chọn: ");

                try {
                    choice = Integer.parseInt(scanner.nextLine());

                    switch (choice) {
                        case 1:
                            Movie movie = new Movie();
                            movie.inputMovie(scanner);
                            manager.addMovie(movie);
                            break;

                        case 2:
                            System.out.print("Nhập ID cần xóa: ");
                            int deleteId = Integer.parseInt(scanner.nextLine());
                            if (manager.deleteById(deleteId)) {
                                System.out.println("Xóa thành công!");
                            } else {
                                System.out.println(" Không tìm thấy phim!");
                            }
                            break;

                        case 3:
                            manager.displayMovies();
                            break;

                        case 4:
                            System.out.print("Nhập ID phim cần sửa: ");
                            int updateId = Integer.parseInt(scanner.nextLine());
                            Movie newMovie = new Movie();
                            newMovie.inputMovie(scanner);
                            if (manager.updateMovie(updateId, newMovie)) {
                                System.out.println("Sửa thành công!");
                            } else {
                                System.out.println(" Không tìm thấy phim!");
                            }
                            break;

                        case 5:
                            System.out.print("Nhập tên phim cần tìm: ");
                            String keyword = scanner.nextLine();
                            manager.searchByTitle(keyword);
                            break;

                        case 6:
                            System.out.print("Nhập rating tối thiểu: ");
                            double rating = Double.parseDouble(scanner.nextLine());
                            manager.filterByRating(rating);
                            break;

                        case 0:
                            System.out.println("Thoát chương trình!");
                            break;

                        default:
                            System.out.println("Lựa chọn không hợp lệ!");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Dữ liệu nhập không hợp lệ!");
                    choice = -1;
                }

            } while (choice != 0);
        }
}
