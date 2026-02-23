
  import java.lang.*;
  
public class CalDemo{
public static void main (String[] args){
     
   Calc obj= new Calc();

     obj.add(3, 3);
     obj.add(10, 10);
  
double area = 3* Calc.PI;
System.out.println("Area:"+ area);
   }
}