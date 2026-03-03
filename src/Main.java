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
            System.out.println("4. Salir");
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

                    System.out.println("salud true=saludable false=enfermo");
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
                    System.out.println("ingrese la mascota a buscar");
                    String nombre1= teclado.next();

                    if (lstlist.isEmpty()){
                        System.out.println("no tienes mascotas");
                        break;
                    }

                    pancracio ms1 =null;

                    for (pancracio p: lstlist){
                        if (p.getNombre().equalsIgnoreCase(nombre1)){
                            ms1= p;
                            break;
                        }
                    }

                    if (ms1 !=null){
                        int opcion2;
                        do {
                            System.out.println("1. Mostrar datos");
                            System.out.println("2. Variar peso");
                            System.out.println("3. Cumplió años");
                            System.out.println("4. Cambiar estado de salud");
                            System.out.println("5. Volver");

                            opcion2 = teclado.nextInt();

                            switch (opcion2) {

                                case 1:
                                    ms1.mostrarficha();
                                    break;

                                case 2:
                                    System.out.println("¿Cuántos kilos desea variar? (negativo para bajar)");
                                    double kilos = teclado.nextDouble();
                                    ms1.variarPeso(kilos);
                                    break;

                                case 3:
                                    System.out.println("¿Cuántos años cumplió?");
                                    int anios = teclado.nextInt();
                                    ms1.cumplirAnios(anios);
                                    break;

                                case 4:
                                    System.out.println("¿Está saludable? (true/false)");
                                    boolean estado = teclado.nextBoolean();
                                    ms1.setSaludable(estado);
                                    break;

                                case 5:
                                    break;

                                default:
                                    System.out.println("Opción inválida.");
                            }

                        } while (opcion2 != 5);

                    } else {
                        System.out.println("Mascota no encontrada.");
                    }

                    break;
                    }












        }while (op !=4);





    }}