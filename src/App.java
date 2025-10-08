public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduzca la nota del primer examen: ");
        double nota1 = Double.parseDouble(System.console().readLine());
        System.out.print("¿Qué nota quieres sacar en el trimestre? ");
        double nota2 = Double.parseDouble(System.console().readLine());
        System.out.printf("Para tener un %.1f en el trimestre debes sacar un %.1f en el segundo examen", nota2,(nota2-nota1*0.4)/0.6);     
    }
}

// 0.4*7 + 0.6x = 8.5
// 0.6x = 8.5 - 0.4*7
// x = (8.5 - 0.4*7) / 0.6