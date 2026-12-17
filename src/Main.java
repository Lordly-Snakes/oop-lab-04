import java.util.ArrayList;
import java.util.Map;

class Program{
    void main() {
        ArrayList<String> strs = new ArrayList<>();
        strs.add("test");
        ArrayList<Integer> nums = new ArrayList<Integer>();
        nums.add(1);
        nums.add(9);
        nums.add(10);
        nums.add(1);
        nums.add(2);



        System.out.println(StreamApiHelper.MedianNums(nums));



        StreamApiHelper.Display(strs);
        strs = (ArrayList<String>) StreamApiHelper.ToUpper(strs);

        StreamApiHelper.Display(strs);

        StreamApiHelper.Display(nums);

        StreamApiHelper.Display(StreamApiHelper.CountQuad(nums));


        try {
            Object v = StreamApiHelper.getLast(strs);
            System.out.println("last obj "+v);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }



        System.out.println("Sum " + StreamApiHelper.sumEven(nums.stream().mapToInt(Integer::intValue).toArray()));


        Map<String,String> test = StreamApiHelper.toStringsMap(strs);

        StreamApiHelper.Display(test);

    }
}
