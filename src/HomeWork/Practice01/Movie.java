package HomeWork.Practice01;

import java.lang.ref.PhantomReference;
import java.time.LocalDate;
import java.util.Scanner;

public class Movie {
    //id
    //title
    //director
    //releaseDate (LocalDate)
    //rating
    private int id;
    private String title;
    private String director;
    private LocalDate releaseDate;
    private double rating;

    public Movie() {
    }

    public Movie(int id, String title, String director, LocalDate releaseDate, double rating) {
        this.id = id;
        this.title = title;
        this.director = director;
        this.releaseDate = releaseDate;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void inputMovie(Scanner scanner) {
        inputId(scanner);
        inputTitle(scanner);
        inputDirector(scanner);
        inputReleaseDate(scanner);
        inputRating(scanner);
    }

    private void inputId(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhập ID: ");
                int value = Integer.parseInt(scanner.nextLine());
                if (value <= 0) {
                    System.out.println("ID phải > 0!");
                } else {
                    this.id = value;
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("ID phải là số nguyên!");
            }
        }
    }

    private void inputTitle(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tiêu đề phim: ");
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Tiêu đề không được để trống!");
            } else {
                this.title = value;
                break;
            }
        }
    }

    private void inputDirector(Scanner scanner) {
        while (true) {
            System.out.print("Nhập đạo diễn: ");
            String value = scanner.nextLine().trim();
            if (value.isEmpty()) {
                System.out.println("Tên đạo diễn không được để trống!");
            } else {
                this.director = value;
                break;
            }
        }
    }

    private void inputReleaseDate(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhập ngày phát hành (yyyy-MM-dd): ");
                this.releaseDate = LocalDate.parse(scanner.nextLine());
                break;
            } catch (Exception e) {
                System.out.println("Sai định dạng ngày! Ví dụ: 2024-12-31");
            }
        }
    }

    private void inputRating(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Nhập đánh giá (0 - 10): ");
                double value = Double.parseDouble(scanner.nextLine());
                if (value < 0 || value > 10) {
                    System.out.println("Rating phải trong khoảng 0 đến 10!");
                } else {
                    this.rating = value;
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Rating phải là số!");
            }
        }
    }

    @Override
    public String toString() {
        return "Movie: ID " + id + " - Title " + title + " - Director " + director + " - Release Date " + releaseDate + " - Rating" + rating;
    }
}
