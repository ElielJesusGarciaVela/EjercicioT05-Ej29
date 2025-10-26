public class App {
    public static void main(String[] args) throws Exception {
        int numIntroducido = 0;
        int num2Introducido = 0;
        boolean correcto = false;
        while (!correcto){
            try{
                numIntroducido = Integer.parseInt(System.console().readLine(
                    "Introduzca un número entero positivo (relativamente grande): "));
                num2Introducido = Integer.parseInt(System.console().readLine(
                    "Introduzca otro número (relativamente pequeño): "));
                if (numIntroducido  <= 0|| num2Introducido <= 0){
                    System.out.println("Introduzca un número positivo mayor que cero");
                } else {
                    correcto = true;
                    }
            } catch (NumberFormatException ex){
                System.out.println("Introduzca un número");
            }
        } 
        System.out.println(
            "Los números enteros positivos menores de "+numIntroducido+" que no son divisibles entre "+num2Introducido+" son los siguientes: ");
        int n = 0;
        while (n < numIntroducido){
            if (n % 3 != 0){
                System.out.print(n+" ");
            }
            n++;
        }
    }
}
