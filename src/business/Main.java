package business;

import validation.Validator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager productManager = new ProductManager();

        do {
            System.out.println("********************PRODUCT MANAGEMENT****************");
            System.out.println("1. Danh sách sản phẩm");
            System.out.println("2. Thêm mới sản phẩm");
            System.out.println("3. Cập nhật sản phẩm");
            System.out.println("4. Xóa sản phẩm");
            System.out.println("5. Tìm kiếm sản phẩm theo tên sản phẩm");
            System.out.println("6. Sắp xếp sản phẩm theo giá tăng dần");
            System.out.println("7. Thoát");
            int choice = Validator.getInt(sc, "Nhập lựa chọn của bạn");

            switch (choice){
                case 1:
                    productManager.getAllProducts();
                    break;
                case 2:
                    productManager.addProduct(sc);
                    break;
                case 3:
                    productManager.updateProduct(sc);
                    break;
                case 4:
                    productManager.deleteProduct(sc);
                    break;
                case 5:
                    productManager.findProductsByName(sc);
                    break;
                case 6:
                    productManager.sortProductsAscOrderPrice();
                    break;
                case 7:
                    boolean flag = true;
                    do {
                        String check = Validator.getString(sc,"Bạn có chắc chắn muốn thoát chương trình không? (Y/N)").toLowerCase();
                        switch (check){
                            case "y":
                                System.err.println("Thoát chương trình");
                                System.exit(0);
                            case "n":
                                System.err.println("Đã hủy thao tác. Quay lại menu");
                                flag = false;
                                break;
                            default:
                                System.err.println("Nhập Y hoặc N");
                        }
                    }while (flag);
                default:
                    System.out.println("Nhập lựa chọn 1 - 7");
            }
        }while (true);
    }
}
