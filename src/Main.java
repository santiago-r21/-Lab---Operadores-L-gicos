import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    String nombreUsuario;
    int edad;
    double saldoCuenta;
    boolean esPremium;
    Scanner scanner = new Scanner(System.in);
        System.out.println("Bienvenido");
        System.out.println("Ingrese su nombre");
        nombreUsuario=scanner.nextLine();
        System.out.println("Ingrese su edad");
        edad=scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese el saldo de su cuenta");
        saldoCuenta=scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Usted es premium?");
        esPremium=scanner.nextBoolean();


boolean accesoExclusivo= (edad>=18)&&esPremium==true;
boolean calificaPromocion= (saldoCuenta>1000)||(edad<25);
boolean perfilIncompleto= (saldoCuenta==0)||!nombreUsuario.equals("invitado");
boolean perfilActivoTotal=!perfilIncompleto && accesoExclusivo || calificaPromocion;

        System.out.println("---------------Su perfil es----------------- ");
        System.out.println("Usted tiene acceso exclusivo: "+accesoExclusivo);
        System.out.println("puede califica para promociones: "+calificaPromocion);
        System.out.println("Su perfil esta completo: "+perfilIncompleto);
        System.out.println("Su perfil esta activo: "+perfilActivoTotal);

        }
    }
