import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner teclado =new Scanner(System.in);
        List<pancracio> lstlist =new ArrayList<>();





        int op;
        do {
            System.out.println("1. nueva mascota");
            System.out.println("2. Mostrar mascota");
            System.out.println("3.Buscar mascota");
            System.out.println("3. Salir");
            op= teclado.nextInt();

            switch (op){
                case 1 :
                    System.out.println("Crear objeto");

                    System.out.println("Especie");
                    String especie = teclado.next();

                    System.out.println("Nombre");
                    String nombre = teclado.next();

                    System.out.println("Edad");
                    int edad = teclado.nextInt();

                    System.out.println("Peso");
                     double peso= teclado.nextDouble();

                    System.out.println("salud");
                    boolean saludable= teclado.nextBoolean();

                    pancracio m1 =new pancracio(nombre,especie,edad,peso,saludable);
                    lstlist.add(m1);

                    break;

                case 2:
                    for (pancracio p: lstlist){

                        System.out.println(p);
                    }
                    break;

                case 3:
                    String nombre1;
                    System.out.println("ingrese la mascota a buscar");
                    nombre1= teclado.next();

                    if (lstlist.isEmpty()){
                        System.out.println("no tienes mascotas");
                    }

                    pancracio ms1 =null;

                    for (pancracio p: lstlist){

                    }












            }
        }while (op !=3);





    }}