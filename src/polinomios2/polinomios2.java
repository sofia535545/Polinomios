package Polinomios2;

import javax.swing.*;

public class polinomios2 { //3x^2-18x^5+2x-10

    public static void main(String[] args) { //3x^2-18x^5+2x-10 // Es el punto de entrada del programa, es lo primero que se ejecuta cuando corres el programa.

        Forma1 F1;//crear objeto de tipo forma1
        String Vs[] = ConstruirPoli("Ingrese polinomio"); //El vector string sera el resultado de construir poli

        //Creacion de los objetos
        F1 = new Forma1(GradoMayor(Vs));
        F1.LlenarPoli(Vs);
        //Vs(1) le dice que el grado del mayor esta en la posicion 1
        //Integer.parseInt lo convierte a entero cuando esta de tipo string 
        //F1 = new Forma1() lo que hace es crear el objeto con dato inicial del grado

        //***nuevo*** cambio se llama a GradoMayor y este es el encargado de retornar el valor mayor
        Forma2 F2 = new Forma2(NumeroTerminos(Vs));
        F2.LlenarPoli(Vs);
        

        Forma3 F3 = new Forma3();
        F3.LlenarPoli(Vs);

        do {
            int opc = Menu();
            switch (opc) {
                case 1:
                    System.out.println("");
                    System.out.println("---Suma de polinomios---");
                    
                    System.out.print("Forma 1: ");
                    F1.Sumar();
                    System.out.println("");
            
                    System.out.print("Forma 2: ");
                    F2.Sumar();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.Sumar();
                    System.out.println("");
                    break;

                case 2:
                    System.out.println("");
                    System.out.println("---Multiplicacion de polinomios---");
                    
                    System.out.print("Forma 1: ");
                    F1.Multiplicar();
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.Multiplicar();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.Multiplicar();
                    System.out.println("");
                    break;

                case 3:
                    System.out.println("");
                    System.out.println("---Insertar termino---");
                    
                    System.out.print("Forma 1: ");
                    F1.InsertarTermino();
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.InsertarTermino();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.InsertarTermino();
                    System.out.println("");
                    break;

                case 4:
                    String AuxVs[] = polinomios2.ConstruirPoli("Ingrese termino a eliminar");//llamado de construir poli para que guarde string    
                    System.out.println("");
                    System.out.println("---Eliminar termino---");
                    
                    System.out.print("Forma 1: ");
                    F1.EliminarTermino(AuxVs);
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.EliminarTermino(AuxVs);
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.EliminarTermino(AuxVs);
                    System.out.println("");
                    break;

                case 5:
                    System.out.println("");
                    System.out.println("---Mostrar forma---");
                    
                    System.out.print("Forma 1: ");
                    F1.MostrarForma();
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.MostrarForma();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.MostrarForma();
                    System.out.println("");
                    break;

                case 6:
                    System.out.println("");
                    System.out.println("---Reconstruir---");
                    
                    System.out.print("Forma 1: ");
                    F1.Reconstruir();
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.Reconstruir();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.Reconstruir();
                    System.out.println("");
                    break;

                case 7:
                    System.out.println("");
                    System.out.println("---Evaluar---");
                    
                    System.out.print("Forma 1: ");
                    F1.Evaluar();
                    System.out.println("");
                    
                    System.out.print("Forma 2: ");
                    F2.Evaluar();
                    System.out.println("");
                    
                    System.out.print("Forma 3: ");
                    F3.Evaluar();
                    System.out.println("");
                    break;
                    
                    case 8:
                        System.out.println("");
                    System.out.println("---Operacion F2+F3=F1---");
                    String Vs2[] = ConstruirPoli("Ingrese segundo polinomio");
                    Forma2 F2b = new Forma2(NumeroTerminos(Vs2)); //guarda primer ingreso
                    F2b.LlenarPoli(Vs2);
                    Forma3 F3b = new Forma3(); //guarda segundo ingreso 
                    F3b.LlenarPoli(Vs2);
                    SumarF2F3(F2, F3b, F1); //llamado para guardar resultado
                    break;

                case 9:
                    System.out.println("");
                    System.out.println("---Operacion F3*F1=F2---");
                    String Vs3[] = ConstruirPoli("Ingrese segundo polinomio");
                    Forma1 F1b = new Forma1(GradoMayor(Vs3)); //
                    F1b.LlenarPoli(Vs3);                   
                    MultiplicarF3F1(F3, F1b, F2);
                    break;

                case 0:
                    System.out.println("Salir del programa");
                    System.exit(0);
                    break;

                default:
                    System.out.println("opcion incorrecta");
            }
        } while (true);
    }
    //menu para que el usuario escoja la operacion que desea realiazar

    public static int Menu() {
        int opc = Integer.parseInt(JOptionPane.showInputDialog("***** Menu principal *****"
                + "\n1. Sumar"
            + "\n2. Multiplicar"
            + "\n3. Insertar termino"
            + "\n4. Eliminar termino"
            + "\n5. Mostrar forma"
            + "\n6. Mostrar polinomio(Reconstruir)"
            + "\n7. Evaluar"
            + "\n8. Sumar F2+F3 resultado en F1"    // ← nuevo
            + "\n9. Multiplicar F3*F1 resultado en F2" // ← nuevo
            + "\n0. Salir"
            + "\nIngrese una opcion"));
        return opc;

    }//cierre de menu

    //funcion para forma 2 ya que este pide la cantidad de terminos como dato inicial
    public static int NumeroTerminos(String[] Vs) {
        int cont = 0;
        for (int i = 0; i < Vs.length; i += 2) { //recorre par
            if (Vs[i] != null && Vs[i+1] != null) { //verificar que si halla datos 
                cont++;                
            }
        }
        return cont;
    }

    //funcion para encontrar el exponente mayor para poner en forma1
    public static int GradoMayor(String[] Vs) {
        int mayor = 0;

        for (int i = 1; i < Vs.length; i += 2) { //recorre impar
            if (Vs[i] != null) { //verificar que si halla datos 
                int exp = Integer.parseInt(Vs[i]); //Convierte texto string a numero real 
                if (exp > mayor) {
                    mayor = exp; // guarda el mayor
                }
            }
        }
        return mayor;
    }

    //posible cierre de clase polinomios
    public static String[] ConstruirPoli(String mensaje) { //se le agrego mensaje para que en cada metodo de las formas se pueda ingresar el dato correspondiente
        int j = 0;

        //Que el usuario ingrese el polinoio entero
        String cadena = JOptionPane.showInputDialog(mensaje);        
        char Vc[] = cadena.toCharArray();
        String Vs[] = new String[Vc.length], s = "";

        //length nos permite saber el tamaño que va a llevar el vector
        for (int i = 0; i < Vc.length; i++) {
            System.out.print("|" + Vc[i] + "|"); //EStructura visual de como separar los vectores
        }

        for (int i = 0; i < Vc.length; i++) {

            //Si en una de las cajas de vector char esta un negativo haga
            //ademas la fucion Character.isDigit(Vc[i])) pregunta si es un numero
            //lo que hace basicamente es preguntar es negativo o es un numero entonces haga lo siguiente
            if (Vc[i] == '-' || Character.isDigit(Vc[i])) {
                s = s + Vc[i];//lo que hace basicamente es que recoge los signos y los numeros hasta que llegue a una variable cuando llegue para y luego guarda el valor del numero entero
                
            } else {
                if (Vc[i] == 'x') {
                    if (s.equals("-")) { 
                        s = "-1";
                    }
                    Vs[j] = s;
                    s = "";
                    j++;
                    if (i + 1 >= Vc.length || Vc[i + 1] != '^') {
                        Vs[j] = "1";
                        j++;
                    }
                } else {
                        if (Vc[i] == '^') {
                            s = "";
                            i++; // salta el ^
                            while (i < Vc.length && Character.isDigit(Vc[i])) {
                                s = s + Vc[i]; // lee todos los digitos del exponente
                                i++;
                            }
                            Vs[j] = s;
                            j++;
                            s = "";
                            i--;
                        }
                }
            }
        }

        if (!"".equals(s)) {
            Vs[j] = s;          // guarda el coeficiente
            j++;
            Vs[j] = "0";        // el exponente es 0
            j++;
        }

        System.out.print("\n");
        for (String V : Vs) { //forma especial de recorrer el vector sin usar indice
            System.out.print("|" + V + "|"); //mostrara el vector string como un vector usando las lineas que separe cada termino
            //V nombre que se le dio para recorrer Vs
        }

        return Vs; //retorna a consruir poli que lo esta llamando con el resultado final despues de hacer todos los procesos
    }//cierra construir poli
    
    //OPERACIONES
    
   // OPERACION 1: Forma2 + Forma3 = Forma1
public static void SumarF2F3(Forma2 f2, Forma3 f3, Forma1 f1) {

    int[] VPF2 = f2.getVPF2();
    int i = 1;                    // recorre Forma2
    Nodo q = f3.getCabeza();      // recorre Forma3

    // buscar grado mayor entre los dos
    int gradoMayor = 0;
    for (int j = 1; j < VPF2.length; j += 2) { //recorre impar forma 2 para los coeficientes 
        if (VPF2[j+1] > gradoMayor) {
            gradoMayor = VPF2[j+1];
        }
    }
    Nodo p = f3.getCabeza();
    while (p != null) {
        if (p.getExp() > gradoMayor) {
            gradoMayor = p.getExp();
        }
        p = p.getLiga();
    }

    // crear vector resultado
    int[] C = new int[gradoMayor + 2];
    C[0] = gradoMayor;

    // sumar los dos
    while (i < VPF2.length && q != null) {
        int expF2 = VPF2[i+1];
        int expF3 = q.getExp();

        if (expF2 == expF3) { //Exponentes iguales
            int pos = gradoMayor - expF2 + 1; //buscar posicion
            C[pos] = VPF2[i] + q.getCoe(); //suma de coeficientes 
            i += 2;
            q = q.getLiga();
        } else if (expF2 > expF3) { //no tiene mismo exponente para sumar en forma 2
            int pos = gradoMayor - expF2 + 1;
            C[pos] = VPF2[i];
            i += 2;
        } else { //no tiene mismo exponente para sumar en forma 3
            int pos = gradoMayor - expF3 + 1;
            C[pos] = q.getCoe();
            q = q.getLiga();
        }
    }

    // sobrantes de Forma2
    while (i < VPF2.length) {
        int pos = gradoMayor - VPF2[i+1] + 1;
        C[pos] = VPF2[i];
        i += 2;
    }

    // sobrantes de Forma3
    while (q != null) {
        int pos = gradoMayor - q.getExp() + 1;
        C[pos] = q.getCoe();
        q = q.getLiga();
    }

    // guardar en Forma1
    f1.setVPF1(C); //guarde en el VPF1 los datos de c a partir del objeto
    f1.setDu(gradoMayor); 

    System.out.print("Resultado F2+F3 en Forma1: ");
    f1.Reconstruir();
    System.out.println();
    
    // mostrar vector
    System.out.print("Vector F1: ");
    int[] resultado = f1.getVPF1();
    for (int j = 0; j < resultado.length; j++) {
        System.out.print("|" + resultado[j] + "|");
    }
    System.out.println();
    
    
}


// OPERACION 2: Forma3 * Forma1 = Forma2
public static void MultiplicarF3F1(Forma3 f3, Forma1 f1, Forma2 f2) {

    int[] VPF1 = f1.getVPF1(); //vector esta dentro de objeto y se guardara en VPF1
    int GradoF1 = f1.getDu();

    // contar terminos de F3
    int termF3 = 0;
    Nodo p = f3.getCabeza();
    while (p != null) {
        termF3++;
        p = p.getLiga();
    }

    // crear vector resultado Forma2
    int[] C = new int[(termF3 + GradoF1 + 1) * 2 + 1];
    int k = 1; //proxima posicion libre

    // recorre cada nodo de F3
    Nodo q = f3.getCabeza();
    while (q != null) {
        // multiplica por cada termino de F1
        for (int i = 1; i <= GradoF1 + 1; i++) {//recorre f1
            int coefR = q.getCoe() * VPF1[i]; //multiplicar coeficientes
            int expR  = q.getExp() + (GradoF1 - i + 1); //sumar exponentes

            // busca en C si ya existe
            int j = 1; //buscando si el exponente ya existe
            while (j < k && C[j+1] != expR) {
                j += 2;
            }

            if (j < k) {
                C[j] += coefR;
            } else {
                C[k] = coefR;
                C[k+1] = expR;
                k += 2;
            }
        }
        q = q.getLiga();
    }

    C[0] = k / 2;
    f2.setVPF2(C);
    f2.setDu(C[0] * 2);

    System.out.print("Resultado F3*F1 en Forma2: ");
    f2.Reconstruir();
    System.out.println();
    
    // mostrar vector
    System.out.print("Vector F2: ");
    int[] resultado = f2.getVPF2();
    for (int j = 0; j < resultado.length; j++) {
        System.out.print("|" + resultado[j] + "|");
    }
    System.out.println();
}
    
    
  
}//cierra clase poli
