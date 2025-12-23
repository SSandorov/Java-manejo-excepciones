public class ExceptionHierarchy {
    /*
    *   Todas las expeciones derivan de la clase base Throwable
    *   La clase Throwable se divide en dos ramas principales:
    *       -   Exception
    *       -   Error
    * 
    *   La clase exception se divide en dos ramas:
    *       -   CheckedException: Java nos va a obligar a manejar estas excepciones
    *       -   UncheckedException: Java no nos va a obligar a manejar estas excepciones
    *   Throwable
    *   |
    *   |   --  Exception   (CheckedException)
    *           |   --  IOException
    *   |               |   --  FileNotFoundException
    *   |
    *   |   --  RuntimeException    (UncheckedException)
    *           |   --  NullPointerException
    *           |   --  ArithmeticException
    *
    */
}
