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
    //метод, возвращающий среднее значение списка целых чисел
    static double medianNums(List<Integer> nums){
        IntStream streamInt = nums.stream().mapToInt(Integer::intValue);
        return streamInt.average().getAsDouble();
    }


    static void display(List list){
        for (var el : list){
            System.out.println(el);
        }
    }

    static void display(Map<String,String> map){
        for (Map.Entry<String,String> el : map.entrySet()){
            System.out.println(el.getKey() + " " + el.getValue());
        }
    }

    //метод, приводящий все строки в списке в верхний регистр и добавляющий к ним префикс «new»
    static List<String> toUpper(List<String> strings){
        return strings.stream().map(s -> "new" + s.toUpperCase()).collect(Collectors.toList());
    }


    //метод, возвращающий список квадратов всех встречающихся только один раз элементов списка
    static List<Integer> countQuad(List<Integer> nums){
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


    //метод, принимающий на вход коллекцию и возвращающий ее последний элемент или кидающий исключение, если коллекция пуста
    static Object getLast(Collection collection) throws Throwable {
        return collection.stream().reduce((first,second) -> second).orElseThrow(()->new ObjectCollectedException());
    }

    //метод, принимающий на вход массив целых чисел, возвращающий сумму чётных чисел или 0, если чётных чисел нет
    static int sumEven(int[] nums){
        IntStream streamInt = Arrays.stream(nums);
        return streamInt.filter((x) ->  x % 2 == 0).sum();
    }

    //метод, преобразовывающий все строки в списке в Map, где первый символ – ключ, оставшиеся – значение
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
