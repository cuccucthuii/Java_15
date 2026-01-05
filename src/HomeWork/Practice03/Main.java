package HomeWork.Practice03;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Product> productList = new ArrayList<>();

        Map<String, Order> orderMap = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== QUẢN LÝ SẢN PHẨM & ĐƠN HÀNG =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Xóa sản phẩm theo ID");
            System.out.println("3. Hiển thị sản phẩm");
            System.out.println("4. Tạo đơn hàng");
            System.out.println("5. Thêm sản phẩm vào đơn hàng");
            System.out.println("6. Hiển thị đơn hàng");
            System.out.println("0. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        addProduct(sc, productList);
                        break;

                    case 2:
                        deleteProduct(sc, productList);
                        break;

                    case 3:
                        productList.forEach(System.out::println);
                        break;

                    case 4:
                        createOrder(sc, orderMap);
                        break;

                    case 5:
                        addProductToOrder(sc, productList, orderMap);
                        break;

                    case 6:
                        displayOrder(sc, orderMap);
                        break;

                    case 0:
                        System.out.println("Thoát chương trình!");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                choice = -1;
            } catch (ProductNotFoundException e) {
                throw new RuntimeException(e);
            } catch (OrderNotFoundException e) {
                throw new RuntimeException(e);
            }

        } while (choice != 0);
    }

    public static void addProduct(Scanner sc, List<Product> products) {
        try {
            System.out.print("Nhập ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Nhập tên: ");
            String name = sc.nextLine();

            System.out.print("Nhập giá: ");
            double price = Double.parseDouble(sc.nextLine());

            if (price <= 0) {
                throw new InvalidPriceException("Giá sản phẩm phải > 0");
            }

            products.add(new Product(id, name, price));
            System.out.println("Thêm sản phẩm thành công!");

        } catch (InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteProduct(Scanner sc, List<Product> products)
            throws ProductNotFoundException {

        System.out.print("Nhập ID cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean removed = products.removeIf(p -> p.getId() == id);

        if (!removed) {
            throw new ProductNotFoundException("Không tìm thấy sản phẩm!");
        }
        System.out.println("Xóa sản phẩm thành công!");
    }

    public static void createOrder(Scanner sc, Map<String, Order> orders) {
        System.out.print("Nhập mã đơn hàng: ");
        String orderCode = sc.nextLine();

        orders.put(orderCode, new Order(orders.size() + 1));
        System.out.println("Tạo đơn hàng thành công!");
    }

    public static void addProductToOrder(Scanner sc,
                                  List<Product> products,
                                  Map<String, Order> orders)
            throws OrderNotFoundException, ProductNotFoundException {

        System.out.print("Nhập mã đơn hàng: ");
        String orderCode = sc.nextLine();

        Order order = orders.get(orderCode);
        if (order == null) {
            throw new OrderNotFoundException("Đơn hàng không tồn tại!");
        }

        System.out.print("Nhập ID sản phẩm: ");
        int id = Integer.parseInt(sc.nextLine());

        Product found = null;
        for (Product p : products) {
            if (p.getId() == id) {
                found = p;
                break;
            }
        }

        if (found == null) {
            throw new ProductNotFoundException("Không tìm thấy sản phẩm!");
        }

        order.addProduct(found);
        System.out.println("Thêm sản phẩm vào đơn hàng!");
    }

    public static void displayOrder(Scanner sc, Map<String, Order> orders)
            throws OrderNotFoundException {

        System.out.print("Nhập mã đơn hàng: ");
        String code = sc.nextLine();

        Order order = orders.get(code);
        if (order == null) {
            throw new OrderNotFoundException("Đơn hàng không tồn tại!");
        }

        order.displayOrder();
    }
}

