import java.util.*;

import java.util.stream.*;
class ass8{
public static void main(String[]args){
	List<String> list=new ArrayList<>(Arrays.asList("Vikas", "Amit", "Sneha", "Rahul", "Priya"));
	List<String> list2=list.stream().sorted().collect(Collectors.toList());
	System.out.println(list2);
}
}