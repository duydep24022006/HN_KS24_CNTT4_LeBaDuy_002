package Cau1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfRecords = scanner.nextInt();
        if (numberOfRecords==0) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }
        List<Integer> inputStudentList = new ArrayList<>();

        for (int i = 0; i < numberOfRecords; i++) {
            inputStudentList.add(scanner.nextInt());
        }

        Set<Integer> scholarshipStudentSet = new HashSet<>(inputStudentList);

        List<Integer> scholarshipStudentList = new ArrayList<>(scholarshipStudentSet);

        Collections.sort(scholarshipStudentList);

        if (scholarshipStudentList.isEmpty()) {
            System.out.println("Số lượng không hợp lệ");
            return;
        }

        System.out.println("Số lượng học sinh nhận học bổng: "
                + scholarshipStudentList.size());

        System.out.println("Danh sách đã sắp xếp:");
        for (int studentId : scholarshipStudentList) {
            System.out.print(studentId + " ");
        }
    }
}