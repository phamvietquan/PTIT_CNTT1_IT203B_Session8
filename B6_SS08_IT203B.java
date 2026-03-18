package B6;

import java.util.Scanner;

public class B6_SS08_IT203B {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Website");
        System.out.println("2. Mobile App");
        System.out.println("3. POS");

        int choice = sc.nextInt();

        SalesChannelFactory factory = null;

        switch (choice) {
            case 1:
                factory = new WebsiteFactory();
                System.out.println("Bạn đã chọn kênh Website");
                break;
            case 2:
                factory = new MobileAppFactory();
                System.out.println("Bạn đã chọn kênh Mobile App");
                break;
            case 3:
                factory = new POSFactory();
                System.out.println("Bạn đã chọn kênh POS");
                break;
        }

        OrderService orderService = new OrderService(factory);

        System.out.println("Nhập giá:");
        double price = sc.nextDouble();

        System.out.println("Nhập số lượng:");
        int qty = sc.nextInt();

        orderService.processOrder("Product", price, qty);
    }
}
