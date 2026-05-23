package view;

import service.BenhAnService;

import java.util.Scanner;

public class Main {
    public static void displayMenu() {

        Scanner sc = new Scanner(System.in);

        BenhAnService service = new BenhAnService();

        while (true) {

            System.out.println("===== MENU =====");
            System.out.println("1. Them moi");
            System.out.println("2. Xoa");
            System.out.println("3. Hien thi");
            System.out.println("4. Thoat");
            System.out.print("Chon chuc nang: ");

            int choose = Integer.parseInt(sc.nextLine());

            switch (choose) {

                case 1:
                    service.themMoi();
                    break;

                case 2:
                    service.xoa();
                    break;

                case 3:
                    service.hienThi();
                    break;

                case 4:
                    System.out.println("Thoat chuong trinh");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Nhap sai!");
            }
        }
    }

    public static void main(String[] args) {
        displayMenu();
    }
}