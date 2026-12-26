
class Father{
    Father(){
        System.out.println("I am Father");
    }
    void show(){
        System.out.println("Print Show");
    }
    void disp(){
        System.out.println("Print Display");
    }
}

class Child extends Father{
    Child(){
        System.out.println("I am Child");
    }
    void disp(){
        System.out.println("Print Display 1");
    }

    void specializedmethod(){
        System.out.println("Specialized method");
    }
}

/**
 * I am Father
   I am Child
   Print Show
   Print Display 1
 */


public class LaunchInh {
        public static void main(String[] args) {
        Father c1 = new Child();  //Up Casting  // We give the reference of Father class so we access all the method that the father has either inherited or overidden but if there is some method or property which only child has then we will not able to access
        c1.show();
        c1.disp();
        // c1.specializedmethod(); // Like here we see we are not able to access

        //So there is on concept that we use called down casting 
        ((Child )c1).specializedmethod(); //This is how we access it
    }    
}
