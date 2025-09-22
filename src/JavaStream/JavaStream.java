package JavaStream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> names = new ArrayList<String>();
		names.add("Abhishek");
		names.add("Dharani");
		names.add("Dhanush");
		names.add("Gopi");
		names.add("Arjun");
		names.add("Arun");
		
		List<String> names1 = Arrays.asList("Akhil","Gokul","Dhinesh");
		
		List<Integer> values = Arrays.asList(1,1,1,2,5,2,3,6,3,4,7,4);
		long a = names.stream().filter(s->s.startsWith("D")).count();
		System.out.println(a);
		 System.out.println("***********"); 
		names.stream().filter(s->s.length()>4).limit(1).forEach(s->System.out.println(s));
		 System.out.println("***********"); 
		names.stream().filter(s->s.contains("n")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		 System.out.println("***********"); 
		names.stream().filter(s->s.contains("n")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		System.out.println("***********");
		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
		//newStream.sorted().forEach(s->System.out.println(s));
		//boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("Gopi"));
		//System.out.println(flag);
		
		List<String> namesHas5 = newStream.filter(s->s.length()==5).map(s->s.toUpperCase()).collect(Collectors.toList());
		System.out.println(namesHas5.get(0));
		
		System.out.println("***********");
		List<Integer> distinctValues = values.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(distinctValues);
		
		
	}

}
