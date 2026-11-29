import java.util.*;
import java.util.stream.*;
class ass4{
public static void main(String[]args){
		List<Integer> list=new ArrayList<>(Arrays.asList(25, 45, 120, 150, 80, 200));
		Optional<Integer> list2= list.stream().filter(i->i>100).findFirst();
		list2.ifPresent(System.out::println);
}
}