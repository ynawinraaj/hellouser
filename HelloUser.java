import java.util.*;
class HelloUser {
    public static void main(String[] args)  {
        Scanner sc =new Scanner(System.in);
            System.out.println("hello user please enter your name: ");
            String name=sc.nextLine();
            System.out.println("enter your lucky number");
            int lucky=sc.nextInt();
            System.out.println("hello"+name+",your lucky number"+lucky+"shows you are really hard working.Keep it up!");

    }
}
