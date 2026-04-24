public class Menu {
    public static void main(String[] args) {
        int choice=1;
        System.out.println("choice 1 is Biriyani");
         System.out.println("choice 2 is Chicken Rice");
          System.out.println("choice 3 is chicken Noodles");
           System.out.println("choice 4 is Mutta Parotta");
            System.out.println("choice 5 is Parotta");
            switch(choice)
            {
                case 1:{
                    System.out.println("you choose the biriyani");
                    break;
                }
                case 2:{
                    System.out.println("you choose the chicken rice");
                    break;
                }
                case 3:{
                    System.out.println("you choose the chicken noodles");
                    break;
                }
                case 4:{
                    System.out.println("you choose the mutta parotta");
                    break;
                }
                case 5:{
                    System.out.println("you choose the paroota");
                    break;
                }
                default:{
                    System.out.println("this is not in menu");
                }
            }
    }
    
}
