package features;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args){
        List<Map<String, Object>> people = List.of(
                Map.of("name", "Alice", "age", 30),
                Map.of("name", "Bob", "age", 25),
                Map.of("name", "Charlie", "age", 35),
                Map.of("name", "Bob", "age", 28),
                Map.of("name", "Charlie", "age", 40)
        );

        List<Object> name = people.stream().map(ele -> ele.get("name")).toList();
        people.stream().map(ele -> ele.get("name")).collect(Collectors.toMap(
                ele->
        ));
        System.out.println(name);
    }
}
