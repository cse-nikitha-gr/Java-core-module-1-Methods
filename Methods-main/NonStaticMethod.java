// public class NonStaticMethod {
//     String title;
//     String author;
//     int price;
//     public void displaybook(){
//         System.out.println("Title: " + title + "\n" +"Author: " +author+"\n" +"Price: "+price);
//     }
//     public static void main(String[] args) {
//         NonStaticMethod b1 = new NonStaticMethod();
//         b1.title = "Jungle Book";
//         b1.author = "Mogli";
//         b1.price = 500;

//         NonStaticMethod b2 = new NonStaticMethod();
//         b2.title = "Ramayana";
//         b2.author = "Valmiki";
//         b2.price = 1000;

//         NonStaticMethod b3 = new NonStaticMethod();
//         b3.title = "Mahabharat";
//         b3.author = "Guru Vyasa";
//         b3.price = 1500;

//         b1.displaybook();
//         System.out.println("***************************");
//         b2.displaybook();
//         System.out.println("***************************");
//         b3.displaybook();

//     }
// }


class NonStaticMethod {

    String ename;
    int eid;
    double salary;

    public void display() {
        System.out.println("Ename: " + ename + "\n"+"Eid: " + eid + "\n" + "Salary: " + salary);
    }

    public static void main(String[] args) {

        NonStaticMethod e1 = new NonStaticMethod();
        NonStaticMethod e2 = new NonStaticMethod();
        NonStaticMethod e3 = new NonStaticMethod();

        e1.ename = "Mushu";
        e1.eid = 101;
        e1.salary = 1000;

        e2.ename = "Mushahid";
        e2.eid = 102;
        e2.salary = 5000;

        e3.ename = "Mushahedulla";
        e3.eid = 103;
        e3.salary = 10000;

        System.out.println();
        e1.display();
        System.out.println();
        System.out.println("***************************");
        System.out.println();
        e2.display();
        System.out.println();
        System.out.println("***************************");
        System.err.println();
        e3.display();
        System.out.println();
        System.out.println("***************************");
    }
}
