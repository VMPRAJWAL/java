class Divideby0error extends Exception{
    public Divideby0error(){
        super("Error: Division by zero is not allowed.");
    }
}
public class Exceptionhandling{
    public static int divide(int a,int b) throws Divideby0error{
        if(b==0){
            throw new Divideby0error();
        }
        return a/b;
    }
    public static void main(String[] args) {
        int num1=10;
        int num2=0;
        try{
            int result=divide(num1,num2);
            System.out.println("Result: "+result);
        }catch(Divideby0error e){
            System.out.println(e.getMessage());
        }
    }
}