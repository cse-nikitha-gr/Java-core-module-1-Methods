// public class OverloadingEx {
//     public static void Details(char a, char b){
//         System.out.println(a+b);
//     }
//         public static void Details(char a, char b, int c){
//         System.out.println(a+b+c);
//     }
//         public static void Details(char a, int b){
//         System.out.println(a+b);
//     }
//     public static void main(String[] args) {
//        Details('A','B');
//        Details('A', 'B', 3);
//        Details('a', 3);
//     }

// }


public class OverloadingEx{
    public static void demo(double a, double b){
        System.out.println("Java");
    }
    public static void demo(int a, double b){
        System.out.println("SQL");
    }
    public static void main(String[] args) {
        demo(2.4,3.2);
        demo(89,56);
        demo('a','j');
    }
    
}