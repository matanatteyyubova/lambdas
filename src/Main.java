public class Main {

    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("Swap: a = " + a + ", b = " + b);
    }
    static void updatePerson(Person person){
        person.name = "Murad";
    }


    public static void main(String[] args) {

        int a =8 ; int b= 12;

        System.out.println("Before: a =" + a + ",b=" + b);
        swap(a,b);
        System.out.println("After: a =" + a + ",b=" + b);



        Person person = new Person("Ali");
        System.out.println("Before Update: Name="+ person.name);
         updatePerson(person);
        System.out.println("After Update: Name="+ person.name);



        StringOperation toUpperCase = (String input) -> input.toUpperCase();
        StringOperation reverse = (String input) -> new StringBuilder(input).reverse().toString();
        StringOperation addPrefix = (String input) -> "Hello "+input;

        System.out.println("Uppercase: " + toUpperCase.operate("Developer"));
        System.out.println("Reversed: " + reverse.operate("Developer"));
        System.out.println("With prefix: " + addPrefix.operate("Developer"));


        MathOperation Addition = (x,y) -> x+y;
        MathOperation Multiplication = (x,y) -> x*y;
        MathOperation Division = (x,y) -> y !=0 ? x/y:0;
        MathOperation Subtraction = (x,y) -> x-y;


        System.out.println("Addition: " + Addition.operate(10, 5));
        System.out.println("Subtraction: " + Subtraction.operate(10, 5));
        System.out.println("Multiplication: " + Multiplication.operate(10, 5));
        System.out.println("Division: " + Division.operate(10, 5));


    }


}
