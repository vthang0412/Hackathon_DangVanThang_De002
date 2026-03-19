package HN_K24_CNTT5_DangVanThang_De002.entity;

import java.util.Scanner;

public class Employee {
    public String empId;
    public String empName;
    public int age;
    public double salary;

    public Employee() {

    }
    public Employee(String empId, String empName, int age, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.age = age;
        this.salary = salary;
    }

    public String getEmpId() {
        return empId;
    }

    public void setEmpId(String empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void inputData(Scanner sc) {
        while (true) {
            System.out.print("Nhap ma NV: ");
            empId = sc.nextLine().trim();
            if (!empId.isEmpty()) {
                break;
            }else {
                System.out.println("Ma nv khong hop le (NV001)");
            }
        }
        while (true) {
            System.out.print("Nhap ten NV: ");
            empName = sc.nextLine().trim();
            if (!empName.isEmpty()) {
                break;
            }
        }
        while (true) {
            System.out.print("Nhap tuoi: ");
            try {
                age = Integer.parseInt(sc.nextLine());
                if (age >= 18) {
                    break;
                }else {
                    System.out.println("Tuoi khong hop le.(tuoi > 18)");
                }
            } catch (Exception e) {

            }
        }
        while (true) {
            System.out.print("Nhap luong: ");
            try {
                salary = Double.parseDouble(sc.nextLine());
                if (salary > 0) {
                    break;
                }else {
                    System.out.println("Luong khong hop le.(luong > 0)");
                }
            } catch (Exception e) {

            }
        }
    }

    public void displayData() {
        System.out.println("Ma nv: " + empId + " | "+ "Ten nv: " + empName + " | " + "Tuoi: " + age + " | " + "Luong: "+ salary);
    }

}
