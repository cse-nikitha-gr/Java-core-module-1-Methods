public class NonStaricVariables {
    String title;
    String author;
    int price;
    public static void main(String[] args) {
        System.out.println();
        NonStaricVariables b1 = new NonStaricVariables();
        b1.title = "Jungle Book";
        b1.author = "Mogli";
        b1.price = 1000;
        System.out.println("Title: "+b1.title +"\n" +"Author: " +b1.author +"\n" +"Price: " +b1.price );
       
        System.out.println("**********************************");

        System.out.println();
        NonStaricVariables b2 = new NonStaricVariables();
        b2.title = "Ramayana";
        b2.author = "Valmiki";
        b2.price = 2000;
        System.out.println("Title: "+b2.title +"\n" +"Author: " +b2.author +"\n" +"Price: " +b2.price );

        System.out.println("**********************************");

        System.out.println();
        NonStaricVariables b3 = new NonStaricVariables();
        b3.title = "Mahabharat";
        b3.author = "Rishi vyasa";
        b3.price = 3000;
        System.out.println("Title: "+b3.title +"\n" +"Author: " +b3.author +"\n" +"Price: " +b3.price );
    }
}
