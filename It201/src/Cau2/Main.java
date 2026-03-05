package Cau2;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập đoạn văn bản từ bàn phím
        String text = scanner.nextLine();
        if(text.trim().length()==0){
            System.out.println("Lỗi: Chuỗi không đc để trống");
            return;
        }
        // Chuyển toàn bộ văn bản về chữ thường
        text = text.toLowerCase();

        // Loại bỏ dấu chấm và dấu phẩy
        text = text.replace(".", "").replace(",", "");

        // Tách các từ dựa trên khoảng trắng
        String[] words = text.split("\\s+");

        // Map: key = độ dài từ, value = danh sách từ có cùng độ dài
        Map<Integer, List<String>> wordMap = new HashMap<>();

        // Thuật toán gom nhóm từ theo độ dài
        for (String word : words) {
            int length = word.length();

            // Nếu độ dài chưa tồn tại trong Map thì tạo mới
            if (!wordMap.containsKey(length)) {
                wordMap.put(length, new ArrayList<>());
            }

            // Kiểm tra trùng từ trước khi thêm
            List<String> wordList = wordMap.get(length);
            boolean isDuplicate = false;

            for (String w : wordList) {
                if (w.equals(word)) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                wordList.add(word);
            }
        }

        // Lấy danh sách các độ dài từ (key)
        List<Integer> lengthList = new ArrayList<>(wordMap.keySet());

        // Thuật toán sắp xếp độ dài tăng dần (Bubble Sort)
        for (int i = 0; i < lengthList.size() - 1; i++) {
            for (int j = i + 1; j < lengthList.size(); j++) {
                if (lengthList.get(i) > lengthList.get(j)) {
                    int temp = lengthList.get(i);
                    lengthList.set(i, lengthList.get(j));
                    lengthList.set(j, temp);
                }
            }
        }

        // In kết quả theo thứ tự độ dài tăng dần
        for (int length : lengthList) {
            System.out.println( "- "+ length+ " Ký tự" + ": " + wordMap.get(length));
        }
    }
}