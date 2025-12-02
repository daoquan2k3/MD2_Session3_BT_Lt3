import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //student();
        employee();
    }
    public static void student(){
        Scanner sc = new Scanner(System.in);
        int totalStudents = 0;
        double sumScore = 0;
        double maxScore = -1;
        double minScore = 11;
        int n;
        do {
            System.out.println("--- MENU ---");
            System.out.println("1. Nhập điểm học viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Thoát");
            System.out.print("Chọn chức năng: ");
            n = sc.nextInt();
            switch (n) {
                case 1:
                    double score;
                    System.out.println("--- NHẬP ĐIỂM ---");
                    System.out.println("Nhập -1 để quay lại Menu chính.");
                    do {
                        System.out.print("Nhập điểm (0-10): ");
                        score = sc.nextDouble();

                        if (score == -1) {
                            System.out.println("Đã quay lại Menu chính.");
                            break;
                        } else if (score < 0 || score > 10) {
                            System.err.println("Điểm không hợp lệ! Vui lòng nhập lại (0-10).");
                        } else {
                            totalStudents++;
                            sumScore += score;
                            if (score > maxScore) {
                                maxScore = score;
                            }
                            if (score < minScore || minScore == 11) {
                                minScore = score;
                            }

                            // Phân loại học lực
                            String rating;
                            if (score >= 9 && score <= 10) {
                                rating = "Xuất sắc";
                            } else if (score >= 8) {
                                rating = "Giỏi";
                            } else if (score >= 7) {
                                rating = "Khá";
                            } else if (score >= 5) {
                                rating = "Trung bình";
                            } else { // score < 5
                                rating = "Yếu";
                            }

                            System.out.println("Điểm: " + score);
                            System.out.println("Học lực: " + rating);
                        }
                    } while (true);
                    break;
                case 2:
                    System.out.println("--- THỐNG KÊ HỌC VIÊN ---");
                    if (totalStudents == 0) {
                        System.out.println("Chưa có dữ liệu");
                    } else {
                        double avgScore = sumScore / totalStudents;
                        System.out.println("* Tổng số học viên đã nhập: " + totalStudents);
                        System.out.println("* Tổng điểm: " + sumScore);
                        System.out.printf("* Điểm trung bình: %.2f\n", avgScore);
                        System.out.println("* Điểm cao nhất: " + maxScore);
                        System.out.println("* Điểm thấp nhất: " + minScore);
                    }
                    break;
                case 3:
                    System.exit(0);
                    sc.close();
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn lại (1-3).");
            }
        } while (n != 3);
    }

    private static final List<Integer> salariesList = new ArrayList<>();

    public static void employee() {
        Scanner sc = new Scanner(System.in);
        int choice;
        int totalEmployees = 0;
        long sumSalary = 0;
        int maxSalary = Integer.MIN_VALUE;
        int minSalary = Integer.MAX_VALUE;
        do {
            System.out.println("--- MENU NHẬP LƯƠNG ---");
            System.out.println("1. Nhập lương nhân viên.");
            System.out.println("2. Hiển thị thống kê.");
            System.out.println("3. Tính tổng số tiền thưởng cho nhân viên.");
            System.out.println("4. Thoát");
            System.out.println("Nhập lựa chọn: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Nhập lương: ");
                    System.out.println("Nếu nhập -1 thì kết thúc quá trình nhập");
                    int salary;
                    do {
                        salary = sc.nextInt();
                        if (salary == -1) {
                            System.out.println("Đã quay lại menu chính");
                            break;
                        } else if (salary < -1 || salary > 500000000) {
                            System.err.println("Giá trị không hợp lệ");
                        } else {
                            salariesList.add(salary);
                            totalEmployees++;
                            sumSalary += salary;
                            if (salary > maxSalary) {
                                maxSalary = salary;
                            }
                            if (salary < minSalary) {
                                minSalary = salary;
                            }
                            if (salary > 0 && salary < 5000000) {
                                System.out.println("Lương: " + salary);
                                System.out.println("Thu nhập thấp");
                            } else if (salary > 5000000 && salary < 15000000) {
                                System.out.println("Lương: " + salary);
                                System.out.println("Thu nhập trung bình");
                            } else if (salary > 15000000 && salary < 50000000) {
                                System.out.println("Lương: " + salary);
                                System.out.println("Thu nhập khá");
                            } else if (salary >= 50000000) {
                                System.out.println("Lương: " + salary);
                                System.out.println("Thu nhập cao");
                            }
                        }
                    } while (true);
                    break;
                case 2:
                    System.out.println("Thông tin nhân viên");
                    if (totalEmployees == 0) {
                        System.out.println("Chưa có thông tin");
                    } else {
                        double avgSalary = (double) sumSalary / totalEmployees;
                        System.out.println("Tổng số nhân viên đã nhập: " + totalEmployees);
                        System.out.printf("Lương trung bình: %.2f\n ", avgSalary);
                        System.out.println("Lương cao nhất: " + maxSalary);
                        System.out.println("Lương thấp nhất: " + minSalary);
                        System.out.println("Tổng tiền lương:" + sumSalary);
                    }
                    break;
                case 3:
                    System.out.println("Chính sách thưởng cho nhân viên");
                    double totalBonus = 0;
                    if (totalEmployees == 0) {
                        System.err.println("Vui lòng nhập thông tin nhân viên");
                        break;
                    }
                    for (int empSalary : salariesList) {
                        double bonusRate = 0;
                        if (empSalary > 5000000 && empSalary < 15000000) {
                            bonusRate = empSalary * 0.10;
                        } else if (empSalary >= 15000000 && empSalary < 50000000) {
                            bonusRate = empSalary * 0.15;
                        } else if (empSalary >= 50000000 && empSalary < 100000000) {
                            bonusRate = empSalary * 0.20;
                        } else if (empSalary >= 100000000) {
                            bonusRate = empSalary * 0.25;
                        } else {
                            bonusRate = empSalary * 0.05;
                        }
                        totalBonus = empSalary + bonusRate;
                    }
                    System.out.printf("Tổng số tiền thưởng cho nhân viên là: %.2f\n", totalBonus);
                    break;
                case 4:
                    System.exit(0);
                    sc.close();
                    break;
                default:
                    System.err.println("Lựa chọn không hợp lệ, vui lòng chọn lại (1-4).");
            }
        } while (choice != 4);
    }
}