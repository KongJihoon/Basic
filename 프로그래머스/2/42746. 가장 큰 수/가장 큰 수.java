import java.util.Arrays;

class Solution {
    public String solution(int[] numbers) {

        String[] stringNumber = Arrays.stream(numbers)
                .mapToObj(String::valueOf)
                .toArray(String[]::new);


        Arrays.sort(stringNumber, (a, b) -> (b + a).compareTo(a + b));

        
        if (stringNumber[0].equals("0")) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();

        for (String number : stringNumber) {
            sb.append(number);
        }




        return sb.toString();
    }
}