public class TestApp{
 
public static void main(String args[]){

Person p1 = new Person();
p1.name="haris";
p1.id=3;
p1.marks1=85;
p1.marks2=95;
double average=p1.calculateaverage();
System.out.println(average);
dosomething(p1);
}
public static void dosomething(Person p){
System.out.println(p.calculateaverage());


}

}