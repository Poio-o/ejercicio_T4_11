public class App {
    public static void main(String[] args) throws Exception {
        try {
            int medianoche = 24 * 60 * 60;
            System.out.println(
                    "A continuación deberá introducir una hora del día, primero introducirá la hora y luego los minutos.");
            int hora = Integer.parseInt(System.console().readLine("hora: "));
            int minuto = Integer.parseInt(System.console().readLine("minuto: "));
            System.out.printf("Desde las %02d:%02d hasta la medianoche faltan %d segundos", hora, minuto,
                    medianoche - (hora * 3600 + minuto * 60));
        } catch (NumberFormatException e) {
            System.out.println("Introduce un número válido");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado");
        }
    }
}
