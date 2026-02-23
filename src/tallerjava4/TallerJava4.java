/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tallerjava4;

import javax.swing.JOptionPane;

/**
 *
 * @author Acer
 */
public class TallerJava4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Ejercicio2();
    }

    public static void Ejercicio1() {
        /*
Un docente, director de grupo desea tener un aplicativo para gestionar información de sus estudiantes, las funciones que desea el docente son las siguientes:
1. Registrar estudiante.
2. Consultar estudiante.
3. Modificar nombre estudiante.
4. Modificar teléfono estudiante.
5. Eliminar estudiante.
6. Imprimir listado.
7. Salir.
         */
        String[] nombresEstudiantes = new String[100];
        String[] numerosDeTelefono = new String[100];
        int contador = 0;
        int opcion = 0;
        while (true) {
            try {
                opcion = Integer.parseInt(JOptionPane.showInputDialog(null, "Opciones:\n"
                        + "1. Registrar estudiante.\n"
                        + "2. Consultar estudiante.\n"
                        + "3. Modificar nombre estudiante.\n"
                        + "4. Modificar teléfono estudiante.\n"
                        + "5. Eliminar estudiante.\n"
                        + "6. Imprimir listado.\n"
                        + "7. Salir.\n"
                        + "Digite una opcion (1-7)", "Menú", JOptionPane.QUESTION_MESSAGE));
                if (opcion < 1 || opcion > 7) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido del menu", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un numero valido del menu", "Error", JOptionPane.ERROR_MESSAGE);
                continue;
            }
            switch (opcion) {
                case 1:
                    String newNombreEstudiante = JOptionPane.showInputDialog("Ingrese el nombre del nuevo estudiante: ");
                    nombresEstudiantes[contador] = newNombreEstudiante;
                    String newNumeroTelefono = JOptionPane.showInputDialog("Ingrese su numero de telefono: ");
                    numerosDeTelefono[contador] = newNumeroTelefono;
                    contador++;
                    break;
                case 2:
                    boolean encontrado = false;
                    String consultarEstudiante = JOptionPane.showInputDialog("Ingrese el nombre del estudiante a consultar: ");
                    for (int i = 0; i < nombresEstudiantes.length; i++) {
                        if (nombresEstudiantes[i] != null && nombresEstudiantes[i].equalsIgnoreCase(consultarEstudiante)) {
                            JOptionPane.showMessageDialog(null, "Nombre:\n" + nombresEstudiantes[i] + "\nTelefono:\n" + numerosDeTelefono[i]);
                            encontrado = true;
                            break;
                        }
                    }
                    if (encontrado == false) {
                        JOptionPane.showMessageDialog(null, "El estudiante no se encuentra registrado.");
                    }
                    break;
                case 3:
                    boolean modificado = false;
                    String modificarEstudiante = JOptionPane.showInputDialog("Ingrese el nombre del estudiante a modificar: ");
                    for (int i = 0; i < nombresEstudiantes.length; i++) {
                        if (nombresEstudiantes[i] != null && nombresEstudiantes[i].equalsIgnoreCase(modificarEstudiante)) {
                            String nuevoNombre = JOptionPane.showInputDialog("Ingrese el nuevo nombre: ");
                            nombresEstudiantes[i] = nuevoNombre;
                            modificado = true;
                            break;
                        }
                    }
                    if (modificado == false) {
                        JOptionPane.showMessageDialog(null, "El estudiante no se encuentra registrado.");
                    }
                    break;
                case 4:
                    boolean modificadoT = false;
                    String modificarTelefono = JOptionPane.showInputDialog("Ingrese el nombre del estudiante a modificar su numero de Telefono: ");
                    for (int i = 0; i < nombresEstudiantes.length; i++) {
                        if (nombresEstudiantes[i] != null && nombresEstudiantes[i].equalsIgnoreCase(modificarTelefono)) {
                            String nuevoTelefono = JOptionPane.showInputDialog("Ingrese el nuevo numero de Telefono: ");
                            numerosDeTelefono[i] = nuevoTelefono;
                            modificadoT = true;
                            break;
                        }
                    }
                    if (modificadoT == false) {
                        JOptionPane.showMessageDialog(null, "El estudiante no se encuentra registrado.");
                    }
                    break;
                case 5:
                    boolean eliminado = false;
                    String eliminarEstudiante = JOptionPane.showInputDialog("Ingrese el nombre del estudiante a eliminar: ");
                    for (int i = 0; i < nombresEstudiantes.length; i++) {
                        if (nombresEstudiantes[i] != null && nombresEstudiantes[i].equalsIgnoreCase(eliminarEstudiante)) {
                            nombresEstudiantes[i] = null;
                            numerosDeTelefono[i] = null;
                            eliminado = true;
                            break;
                        }
                    }
                    if (eliminado == false) {
                        JOptionPane.showMessageDialog(null, "El estudiante no se encuentra registrado.");
                    }
                    break;
                case 6:
                    String lista = "";
                    for (int i = 0; i < contador; i++) {
                        int listado = i + 1;
                        if (nombresEstudiantes[i] != null) {
                            lista += +listado + ". " + nombresEstudiantes[i] + " | " + numerosDeTelefono[i] + "\n";
                        }
                    }
                    JOptionPane.showMessageDialog(null, lista, "Listado Estudiantil", JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 7:
                    return;
            }
        }

    }

    public static void Ejercicio2() {
        /*
            2.      Diseñe un algoritmo para organizar la venta de boletas en línea para el ingreso a un concierto, 
            cada persona que desee comprar debe presentar su cédula de ciudadanía, 
            el programa debe leer y agregar a una lista el número del documento de identidad. 
            En el caso de que la identificación ya este registrada, quiere decir que ya compro, 
            el algoritmo debe revisar si ya llego al límite personal de compra que es 4 boletas, 
            en dicho caso debe mostrar un mensaje que rechace la venta de la boleta, 
            si no ha llegado al límite solo debe permitir comprar la cantidad de boletas hasta llegar al límite, 
            en el momento que la venta se realice, el algoritmo debe mostrar la cantidad total de boletas vendidas y la cantidad disponibles,
            cuando esta cantidad llegue a cero, muestre un mensaje y finalice.
         */
        String cedula = "";
        String[] numerosDeIdentificacion = new String[100000];
        int[] cantidadDeBoletas = new int[100000];
        int contador = 0;
        int asientosDelConcierto = 100000;
        int asientosDisponibles = asientosDelConcierto;
        int totalBoletasVendidas = 0;
        while (asientosDisponibles > 0) {
            cedula = JOptionPane.showInputDialog(null, "Menú de compra de boletas\n"
                    + "Por favor escriba su numero de cedula\n"
                    + "(Digite 1 para salir)", "Boleteria", JOptionPane.QUESTION_MESSAGE);
            if (cedula.equals("1")) {
                break;
            }
            boolean usuarioEncontrado = false;
            for (int i = 0; i < contador; i++) {
                if (numerosDeIdentificacion[i] != null && numerosDeIdentificacion[i].equalsIgnoreCase(cedula)) {
                    usuarioEncontrado = true;
                    int boletasDisponibles = 4 - cantidadDeBoletas[i];
                    if (boletasDisponibles == 0) {
                        JOptionPane.showMessageDialog(null, "C.C. " + numerosDeIdentificacion[i] + "\n"
                                + "Boletas Compradas: " + cantidadDeBoletas[i] + "\n"
                                + "Boletas Disponibles: " + boletasDisponibles + "\n"
                                + "¡Ya ha comprado 4 boletas NO es posible comprar mas!");
                        break;
                    } else {
                        int numeroBoletas = 0;
                        while (true) {
                            try {
                                numeroBoletas = Integer.parseInt(JOptionPane.showInputDialog("C.C. " + numerosDeIdentificacion[i] + "\n"
                                        + "Boletas Compradas: " + cantidadDeBoletas[i] + "\n"
                                        + "Ingrese la cantidad de boletas a comprar tiene " + boletasDisponibles + " boletas disponibles:"));
                                if (numeroBoletas > boletasDisponibles) {
                                    JOptionPane.showMessageDialog(null, "¡Las boletas disponibles son: " + boletasDisponibles + "!", "Error", JOptionPane.ERROR_MESSAGE);
                                    continue;
                                } else if (numeroBoletas <= 0) {
                                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                                }
                            } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                            }
                            cantidadDeBoletas[i] += numeroBoletas;
                            asientosDisponibles -= numeroBoletas;
                            totalBoletasVendidas += numeroBoletas;
                            JOptionPane.showMessageDialog(null, "Compra realizada con exito\n" + "Asientos del concierto: "
                                    + asientosDelConcierto + "\nBoletas vendidas: " + totalBoletasVendidas + "\nAsientos disponibles: " + asientosDisponibles
                            );
                            break;

                        }

                    }

                }
            }
            if (usuarioEncontrado) {
                continue;
            }
            int numeroBoletas = 0;
            while (true) {
                try {
                    numeroBoletas = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de boletas a comprar\n"
                            + "(Recuerde que el maximo personal es de 4 boletas)"));
                    if (numeroBoletas > 4) {
                        JOptionPane.showMessageDialog(null, "El maximo personal de boletas es de 4", "Error", JOptionPane.ERROR_MESSAGE);
                        continue;
                    } else if (numeroBoletas <= 0) {
                        JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Ingrese un numero valido", "Error", JOptionPane.ERROR_MESSAGE);
                }
                numerosDeIdentificacion[contador] = cedula;
                cantidadDeBoletas[contador] = numeroBoletas;
                asientosDisponibles -= numeroBoletas;
                totalBoletasVendidas += numeroBoletas;
                contador++;
                JOptionPane.showMessageDialog(null, "Compra realizada con exito\n" + "Asientos del concierto: "
                                    + asientosDelConcierto + "\nBoletas vendidas: " + totalBoletasVendidas + "\nAsientos disponibles: " + asientosDisponibles
                            );
                break;
            }

        }
if (asientosDisponibles== 0) {
    JOptionPane.showMessageDialog(null, "!Las boletas se han agotado!");
}
    }
}
