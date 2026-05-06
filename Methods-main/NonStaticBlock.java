public class NonStaticBlock {
    {
        System.out.println("Non Static Block");
    }
    public NonStaticBlock(){
        System.out.println("Zero-arg Constructor");
    }
    public static void main(String[] args){
        System.out.println("Main Method");
        new NonStaticBlock();
    }
}
