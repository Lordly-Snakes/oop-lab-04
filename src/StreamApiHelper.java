import com.sun.jdi.ObjectCollectedException;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamApiHelper
{
    static double MedianNums(List<Integer> nums){
        IntStream streamInt = nums.stream().mapToInt(Integer::intValue);
        return streamInt.average().getAsDouble();
    }


    static void Display(List list){
        for (var el : list){
            System.out.println(el);
        }
    }

    static void Display(Map<String,String> map){
        for (Map.Entry<String,String> el : map.entrySet()){
            System.out.println(el.getKey() + " " + el.getValue());
        }
    }

    static List<String> ToUpper(List<String> strings){
        var t = strings.stream().map(String::toUpperCase).toList();
        strings.clear();
        strings.addAll(t);
        return strings;

    }


    static List<Integer> CountQuad(List<Integer> nums){
        Map<Integer, Long> freq = nums.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        IntStream streamInt = nums.stream().mapToInt(Integer::intValue);
        List<Integer> res = new java.util.ArrayList<>();
        streamInt.forEach(
                (x) ->{
                    if(freq.get(x) == 1)
                        res.add(x * x);

                }
        );

        return res;
    }



    static Object getLast(Collection collection) throws Throwable {
        return collection.stream().reduce((first,second) -> second).orElseThrow(()->new ObjectCollectedException());
    }

    static int sumEven(int[] nums){
        IntStream streamInt = Arrays.stream(nums);
        return streamInt.filter((x) ->  x % 2 == 0).sum();
    }

    static Map<String,String> toStringsMap(List<String> strings){
        List<String> list = new java.util.ArrayList<>(List.of());
        list.addAll(strings);
        return list.stream().collect(
          Collectors.toMap(
            s -> String.valueOf(s.charAt(0)),
            s -> s.substring(1)
          )
        );
    }
}
