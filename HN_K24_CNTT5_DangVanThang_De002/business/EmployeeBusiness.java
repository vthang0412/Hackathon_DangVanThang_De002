package HN_K24_CNTT5_DangVanThang_De002.business;

import HN_K24_CNTT5_DangVanThang_De002.entity.Employee;

import java.util.List;
import java.util.Scanner;

public class EmployeeBusiness {
    List<Employee> employees;

    public EmployeeBusiness(List<Employee> employees) {
        this.employees = employees;
    }

    private static final EmployeeBusiness INSTANCE = new EmployeeBusiness();
    private EmployeeBusiness() {

    }
    public static EmployeeBusiness getInstance() {
        return INSTANCE;
    }
    public void displayAll() {
        if (employees.isEmpty()) {
            System.out.println("Danh sach rong");
        }
        for (Employee e : employees) {
            e.displayData();
        }
    }

    public void add(Employee e) {
        for (Employee x : employees) {
            if (x.empId.equalsIgnoreCase(e.empId)) {
                System.out.println("Trung ma nhan vien");
                return;
            }
        }
        employees.add(e);
    }

    public void update(String id, Scanner sc) {
        for (Employee e : employees) {
            if (e.empId.equalsIgnoreCase(id)) {
                e.inputData(sc);
                return;
            }
        }
        System.out.println("Khong ton tai");
    }

    public void delete(String id) {
        int size = employees.size();
        employees.removeIf(e -> e.empId.equalsIgnoreCase(id));
        if (employees.size() == size) {
            System.out.println("Khong ton tai");
        }
    }

    public void search(String name) {
        int count = 0;
        for (Employee e : employees) {
            if (e.empName.toLowerCase().contains(name.toLowerCase())) {
                e.displayData();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Khong tim thay");
        } else {
            System.out.println("Tong: " + count);
        }
    }
}

