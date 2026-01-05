package HomeWork.Practice02;


import java.util.ArrayList;
import java.util.Optional;

public class SubjectManager<T extends Subject> {

    private ArrayList<T> subjects = new ArrayList<>();

    public void add(T subject) {
        subjects.add(subject);
        System.out.println("✔ Thêm môn học thành công!");
    }

    public void display() {
        if (subjects.isEmpty()) {
            System.out.println("Danh sách môn học trống!");
            return;
        }
        subjects.forEach(System.out::println);
    }

    public void deleteByCode(String code) {
        boolean removed = subjects.removeIf(
                s -> s.getCode().equalsIgnoreCase(code)
        );

        if (!removed) {
            System.out.println(" Không tìm thấy môn học cần xóa!");
        } else {
            System.out.println("Xóa môn học thành công!");
        }
    }

    public void searchByName(String keyword) {
        Optional<T> result = subjects.stream()
                .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()))
                .findFirst();

        result.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Không có môn học phù hợp")
        );
    }

    public void filterByCredits() {
        subjects.stream()
                .filter(s -> s.getCredits() > 3)
                .forEach(System.out::println);
    }
}

