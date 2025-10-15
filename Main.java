import java.util.ArrayList;
import java.util.List;

public class Main {
    static int add(String numbers){
        String regex = "[,\\n\\;\\//\\:\\|]";
        String[] nums = numbers.split(regex);
        int sum = 0;
        List<String> negativeNums = new ArrayList<>();
        for(String num: nums){
            if(num.equals("")){
                continue;
            }
            else if(num.charAt(0) == '-') {
                negativeNums.add(num);
                continue;
            }
            sum += Integer.parseInt(num);
        }
        if(!negativeNums.isEmpty()){
            throw new RuntimeException("negative numbers not allowed " + negativeNums);
        }
        return sum;
    }
    public static void main(String[] args) {
        String numbers = "//;\n1;2;";
        System.out.println(add(numbers));
    }
}
