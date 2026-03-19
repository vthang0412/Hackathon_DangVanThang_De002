package HN_K24_CNTT5_DangVanThang_De002.presentation;

import HN_K24_CNTT5_DangVanThang_De002.business.EmployeeBusiness;
import HN_K24_CNTT5_DangVanThang_De002.entity.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> list = new ArrayList<>();
        EmployeeBusiness bus = new EmployeeBusiness(list);
        int choice = 0;
        do {
            System.out.println("\n=================Quan ly nhan vien==============");
            System.out.println("1. Hien thi dsach toan bo nhan vien");
            System.out.println("2. Them moi nhan vien");
            System.out.println("3. Cap nhat thong tin nhan vien theo ma nhan vien");
            System.out.println("4. Xoa nhan vien theo ma nhan vien");
            System.out.println("5. Tim kiem nhan vien theo ten");
            System.out.println("6. Loc danh sach nhan vien xuat sac");
            System.out.println("7. Sap xep nhan vien giam dan theo luong");
            System.out.println("8. Thoat");
            System.out.println("Lua chon cua ban: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    bus.displayAll();
                    break;
                case 2:
                    Employee e = new Employee();
                    e.inputData(sc);
                    bus.add(e);
                    System.out.println("Them thong tin nhan vien thanh cong");
                    break;
                case 3:
                    System.out.print("Nhap ma nhan vien can sua: ");
                    bus.update(sc.nextLine(), sc);
                    System.out.println("Ma nhan vien da sua thanh cong");
                    break;
                case 4:
                    System.out.print("Nhap ma nhan vien can xoa: ");
                    bus.delete(sc.nextLine());
                    System.out.println("Xoa thanh cong ma nhan vien");
                    break;
                case 5:
                    System.out.print("Nhap ten nhan vien can tim kiem: ");
                    bus.search(sc.nextLine());
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("Lua chon khong hop le");

            }
        } while (choice != 8);
    }
}
