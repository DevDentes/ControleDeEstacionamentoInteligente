package util;

public class Validador {
    public static boolean validarPlaca(String placa) {
        return placa != null && !placa.trim().isEmpty();
    }

    public static boolean validarAno(int ano) {
        return ano > 0 && ano <= 2026;
    }

    public static boolean validarHoras(int horas) {
        return horas >= 0;
    }
}