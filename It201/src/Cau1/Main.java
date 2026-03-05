package Cau1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập số lượng bản ghi (có thể bị trùng)
        int numberOfRecords = scanner.nextInt();
        if (numberOfRecords==0) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }
        // List dùng để lưu danh sách mã học sinh đầu vào
        List<Integer> inputStudentList = new ArrayList<>();

        for (int i = 0; i < numberOfRecords; i++) {
            inputStudentList.add(scanner.nextInt());
        }

        // Set dùng để loại bỏ các mã học sinh bị trùng lặp
        Set<Integer> scholarshipStudentSet = new HashSet<>(inputStudentList);

        // Chuyển từ Set sang List để phục vụ việc sắp xếp
        List<Integer> scholarshipStudentList = new ArrayList<>(scholarshipStudentSet);

        // Sắp xếp danh sách mã học sinh theo thứ tự tăng dần
        Collections.sort(scholarshipStudentList);

        // Kiểm tra danh sách rỗng
        if (scholarshipStudentList.isEmpty()) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }

        // In ra số lượng học sinh nhận học bổng
        System.out.println("Số lượng học sinh nhận học bổng: "
                + scholarshipStudentList.size());

        // In ra danh sách mã học sinh đã được sắp xếp
        System.out.println("Danh sách đã sắp xếp:");
        for (int studentId : scholarshipStudentList) {
            System.out.print(studentId + " ");
        }
    }
}