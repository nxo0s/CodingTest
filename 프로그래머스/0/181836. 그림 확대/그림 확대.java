class Solution {
    public String[] solution(String[] picture, int k) {
        String[] answer = new String[picture.length * k];
        int index = 0;

        for (String row : picture) {
            StringBuilder expanded = new StringBuilder();

            for (int i = 0; i < row.length(); i++) {
                char pixel = row.charAt(i);

                for (int j = 0; j < k; j++) {
                    expanded.append(pixel);
                }
            }

            String expandedRow = expanded.toString();

            for (int j = 0; j < k; j++) {
                answer[index] = expandedRow;
                index++;
            }
        }

        return answer;
    }
}