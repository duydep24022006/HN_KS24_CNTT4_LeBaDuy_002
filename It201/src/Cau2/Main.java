package Cau2;

import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String text = scanner.nextLine();
        if(text.trim().length()==0){
            System.out.println("Lỗi: Chuỗi không đc để trống");
            return;
        }
        text = text.toLowerCase();

        text = text.replace(".", "").replace(",", "");

        String[] words = text.split("\\s+");

        Map<Integer, List<String>> wordMap = new HashMap<>();

        for (String word : words) {
            int length = word.length();

            if (!wordMap.containsKey(length)) {
                wordMap.put(length, new ArrayList<>());
            }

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

        List<Integer> lengthList = new ArrayList<>(wordMap.keySet());

        for (int i = 0; i < lengthList.size() - 1; i++) {
            for (int j = i + 1; j < lengthList.size(); j++) {
                if (lengthList.get(i) > lengthList.get(j)) {
                    int temp = lengthList.get(i);
                    lengthList.set(i, lengthList.get(j));
                    lengthList.set(j, temp);
                }
            }
        }

        for (int length : lengthList) {
            System.out.println( "- "+ length+ " Ký tự" + ": " + wordMap.get(length));
        }
    }
}
