package HomeWork.Practice01;

import java.util.ArrayList;
import java.util.List;

public class MovieManagement<T extends Movie> {
    List<T> movies = new ArrayList<>();

    public void addMovie(T movie) {
        movies.add(movie);
        System.out.println("✔ Thêm phim thành công!");
    }

    public void displayMovies() {
        if (movies.isEmpty()) {
            System.out.println("Danh sách phim trống!");
            return;
        }
        for (T m : movies) {
            System.out.println(m);
        }
    }

    public boolean deleteById(int id) {
        for (T m : movies) {
            if (m.getId() == id) {
                movies.remove(m);
                return true;
            }
        }
        return false;
    }

    public boolean updateMovie(int id, T newMovie) {
        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).getId() == id) {
                movies.set(i, newMovie);
                return true;
            }
        }
        return false;
    }

    public void searchByTitle(String keyword) {
        boolean found = false;
        for (T m : movies) {
            if (m.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(m);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy phim phù hợp!");
        }
    }

    public void filterByRating(double minRating) {
        boolean found = false;
        for (T m : movies) {
            if (m.getRating() >= minRating) {
                System.out.println(m);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Không có phim nào thỏa điều kiện!");
        }
    }
}
