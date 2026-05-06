public class MethodOverloading {
    public static void Add(int a, int b){
        System.out.println(a+b);
    }
        public static void Add(int a, int b, int c){
        System.out.println(a+b+c);
    }
        public static void Add(double a, double b){
        System.out.println(a+b);
    }
        public static void Add(int a, double b){
        System.out.println(a+b);
    }
    public static void main(String[] args) {
        Add(2,3,5); //10
        Add(5.5, 2.0); //7.5
        Add(2,3); //5
        Add(2,3.5); //5.5
    }
}
