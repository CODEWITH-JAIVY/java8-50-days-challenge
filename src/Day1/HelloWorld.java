package Day1;

public class HelloWorld
{
    // write hello word using lambda expression
    public static void main(String[] args) {



          ///  own functional  interface
        @FunctionalInterface
        interface Geeting {
            void greed (String name ) ;
        }

        // Lambda expression is an anonymous function introduced in Java 8
        // It is a shorthand notation for functional programming

        // A lambda implements a @FunctionalInterface (interface with exactly ONE abstract method)
        // Syntax:  (parameters) -> expression
        //          (parameters) -> { statements; }

        // ============================================================
        // BEFORE Java 8 → Anonymous Inner Class (old way)
        // ============================================================

        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println(" Hello word  using  old way  ");
            }
        } ;
        oldWay.run();

        // ============================================================
        // JAVA 8 → Lambda Expression (new way)
        // ============================================================
        // Runnable is a @FunctionalInterface with one method: run()
        // So we can replace the whole anonymous class with a lambda!

      Runnable lambda = ()->{
          System.out.println("Hello world  using lambada expression ");
      }   ;
      lambda.run();

      /// JAVA 8 LAMBADA USING PARAMETER
        Geeting  lam = (name )->{
            System.out.println("my self " + name );
        } ;
        lam.greed("Sanjeet ");
    }
}