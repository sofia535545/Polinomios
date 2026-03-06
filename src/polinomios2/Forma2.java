
package Polinomios2;

import javax.swing.JOptionPane;

public class Forma2 {

    //atributos
    private int Du, VPF2[];

    public Forma2(int Terminos ) {
        Du = Terminos*2;
        this.VPF2 = new int[Du+1];
        VPF2[0]=Terminos;
    }

    //getter and setter

    public int getDu() {
        return Du;
    }

    public void setDu(int du) {
        Du = du;
    }

    public int[] getVPF2() {
        return VPF2;
    }

    public void setVPF2(int[] VPF2) {
        this.VPF2 = VPF2;
    }

    public int getVPF2(int i) {
        return VPF2[i];
    }

    public void setVPF2(int d, int i) {
        this.VPF2[i] = d;
    }

    //construccion
    public void LlenarPoli(String Vs[]){
    int pos = 1;
    VPF2[0] = Du/2;

    for(int j = 0; j < Vs.length; j += 2){ //empieza en 0, avanza de 2 en 2
        if (Vs[j] != null && Vs[j+1] != null) {
            VPF2[pos] = Integer.parseInt(Vs[j]);      //coeficiente
            VPF2[pos+1] = Integer.parseInt(Vs[j+1]);  //exponente
            pos += 2;                                  //avanza de 2 en 2
        }
    }
}
    
    public void Ajustar(){
        int[] AuxVPF2 = new int[VPF2.length]; // vector auxiliar
        int pos = 1;   // posición en el auxiliar
        int terms = 0; // contador de términos que quedan

        for (int i = 1; i < VPF2.length; i += 2) { // recorre de 2 en 2
            if (VPF2[i] != 0) {                     // si el coeficiente no es cero
                AuxVPF2[pos] = VPF2[i];             // copia coeficiente
                AuxVPF2[pos + 1] = VPF2[i + 1];    // copia exponente
                pos += 2;                            // avanza de 2 en 2
                terms++;                             // cuenta el término
            }
        }

        AuxVPF2[0] = terms; // actualiza número de términos
        this.VPF2 = AuxVPF2; // reemplaza el vector original
        this.Du = terms * 2;  // actualiza Du
        
    }
    
    public void Sumar() {  //2x^5+5x-3      
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese polinomio para sumar ");
        //casos  
        //pasar de string a numero segundo polinomio 
        //Ahorrar linea de codigo se crea un nuevo objeto que llame casi todo lo de VPF1
        
        Forma2 F3 = new Forma2(polinomios2.NumeroTerminos(AuxVs));  // crea objeto para realizar nuevas operaciones de nuevo polinomio
        F3.LlenarPoli(AuxVs);                                    // llena su vector haciendo un llamado
        int[] B = F3.getVPF2();                               // saca el vector ya llenado mirando con get
        int TerminoB = F3.getDu();                                 // saca el grado mirando con get
        
        //Vs ya esta convertido en llenarpoli VPF1
        
        //Crear tamaño de vector que guardara los resultados 
        int[] C = new int[(VPF2[0] + TerminoB) * 2 + 1];
        int i = 1;//recorre VPF2
        int k = 1;
        int p = 1;//recorre B 
    
        while (i < VPF2.length && p < B.length) {
            if (VPF2[i+1] == B[p+1]) { //Si los exponentes son iguales
                C[k] = VPF2[i] + B[p]; //suma coeficientes
                C[k+1] = VPF2[i+1]; //tienen el mismo exponente
                i+=2;
                p+=2;  //avanza de 2 en 2 porque B tiene coe y exp juntos
                k+=2;
            } else if (VPF2[i+1] > B[p+1]) {  // VPF2 mayor → copia VPF2
            C[k] = VPF2[i];
            C[k+1] = VPF2[i+1];
            k += 2; i += 2;

        } else {                           // B mayor → copia B
            C[k] = B[p];
            C[k+1] = B[p+1];
            k += 2; p += 2;
        }
        }
        
        //terminos que quedan sobrando 
        // sobrantes de VPF2
    while (i < VPF2.length) {
        C[k] = VPF2[i];
        C[k+1] = VPF2[i+1];
        k += 2; i += 2;
    }

    // sobrantes de B
    while (p < B.length) {
        C[k] = B[p];
        C[k+1] = B[p+1];
        k += 2; p += 2;
    }
        
        // PASO 1: Guardar resultado en VPF1
        C[0] = k/2;       //número de términos usados
        this.VPF2 = C; //guarda resultados coeficientes
        this.Du = C[0]*2; //guarda grados

        // PASO 2: Mostrar polinomio        
        System.out.print("\nResultado de la suma en polinomio: ");
        Reconstruir(); //Llamada de reconstruir para que lo muestre el resultado en polinomio
        System.out.println(); //salto de linea
        
        //2.1 mostrar vector
        System.out.print("\nResultado en forma de vector: ");
        for(int j = 0; j < C.length; j++){           
            System.out.print("|" + C[j] + "|");
        }

    }

    public void Multiplicar() {
    String AuxVs[] = polinomios2.ConstruirPoli("Ingrese polinomio para multiplicar");
    Forma2 F2 = new Forma2(polinomios2.NumeroTerminos(AuxVs));
    F2.LlenarPoli(AuxVs);
    int[] B = F2.getVPF2();

    // vector resultado
    int[] C = new int[(VPF2[0] + B[0]) * 2 + 1];
    int k = 1;

    // recorre cada termino de B
    for (int p = 1; p < B.length; p += 2) {

        // multiplica por cada termino de VPF2
        for (int i = 1; i < VPF2.length; i += 2) {
            int coefR = VPF2[i] * B[p];      // multiplica coeficientes
            int expR  = VPF2[i+1] + B[p+1];  // suma exponentes

            // busca en C si ya existe ese exponente
            int j = 1;
            while (j < k && C[j+1] != expR) {
                j += 2;
            }

            if (j < k) {        // lo encontro → suma
                C[j] += coefR;
            } else {            // no lo encontro → inserta
                C[k] = coefR;
                C[k+1] = expR;
                k += 2;
            }
        }
    }

    this.VPF2 = C;
    Ajustar();

    System.out.print("Resultado: ");
    Reconstruir();
    System.out.println();
    for (int j = 0; j < VPF2.length; j++) {
        System.out.print("|" + VPF2[j] + "|");
    }
}

    public void InsertarTermino() {
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese termino a insertar");
    int CoeNuevo = Integer.parseInt(AuxVs[0]);
    int ExpNuevo = Integer.parseInt(AuxVs[1]);
    int k = 1;
    int newTerminos = VPF2[0] + 1;
    int[] AuxVPF2 = new int[(newTerminos * 2) + 3]; //Toca ponerle 3 porque sino se sale del tamaño
    AuxVPF2[0] = newTerminos;
    boolean existe = false;

    // 1 el exponente ya existe
    for (int i = 1; i < VPF2.length; i += 2) {
        if (VPF2[i + 1] == ExpNuevo) {
            VPF2[i] += CoeNuevo;
            existe = true;
        }
    }

    // 2 no existe
        if (!existe) {
            for (int i = 1; i < VPF2.length - 1; i += 2) {
                if (ExpNuevo > VPF2[i + 1] && !existe) {
                    AuxVPF2[k] = CoeNuevo;
                    AuxVPF2[k + 1] = ExpNuevo;
                    k += 2;
                    existe = true;
                    AuxVPF2[k] = VPF2[i];     // ✅ copia el actual después
                    AuxVPF2[k + 1] = VPF2[i + 1];
                    k += 2;
                } else {                        // ✅ else, no copia dos veces
                    AuxVPF2[k] = VPF2[i];
                    AuxVPF2[k + 1] = VPF2[i + 1];
                    k += 2;
                }
            }

            if (!existe) {
                AuxVPF2[k] = CoeNuevo;
                AuxVPF2[k + 1] = ExpNuevo;
            }

            this.VPF2 = AuxVPF2;
            this.Du = newTerminos * 2;
        }
    
    //mostrar mensaje 

    System.out.println("resultado: ");
    Reconstruir();  //muestra el polinomio mas organizado
        
        //muestra vector 
        System.out.println("\nVector resultado: ");
        for (int i = 0; i < VPF2.length; i++) {
            System.out.print("|" + VPF2[i] + "|");
    
    }
    }


    public void EliminarTermino(String AuxVs[]) {
       
        //casos para poder eliminar
        //Extraer coeficiente y exponente a numero
        //llamado de construir poli para que guarde string        
        int ExpNuevo = Integer.parseInt(AuxVs[1]);

        //casos 
        // recorre de 2 en 2 desde posición 1
    // posición impar = coeficiente
    // posición impar+1 = exponente
        for(int l = 1; l < VPF2.length; l+=2){
            if(VPF2[l + 1] == ExpNuevo){
                VPF2[l] = 0;
                VPF2[l + 1] = 0;
                Ajustar(); //limpia los ceros                           
            }
        }
        
        //mostrar resultado del nuevo polinomio al eliminar 
        System.out.println("El resultado del nuevo polinomio es ");
        Reconstruir();  //muestra el polinomio mas organizado
        
        //muestra vector 
        System.out.println("\nVector resultado: ");
        for (int i = 0; i < VPF2.length; i++) {
            System.out.print("|" + VPF2[i] + "|");
    }
    }

    public void MostrarForma() {

        for (int pos = 0; pos < VPF2.length; pos++) {
            System.out.print("|" + VPF2[pos] + "|");
        }
    }

    public void Reconstruir() {
    for (int pos = 1; pos < VPF2.length; pos += 2) {
        String signo = "";
        if (pos > 1 && VPF2[pos] > 0) {
            signo = "+";
        }
        if (VPF2[pos] != 0) {
            if (VPF2[pos+1] != 1 && VPF2[pos+1] != 0) {
                System.out.print(signo + VPF2[pos] + "x^" + VPF2[pos+1]);
            } else if (VPF2[pos+1] == 1) {  
                System.out.print(signo + VPF2[pos] + "x");
            } else if (VPF2[pos+1] == 0) {  
                System.out.print(signo + VPF2[pos]);
            }
        }
    }
}

    public void Evaluar() {
        String Variable = JOptionPane.showInputDialog("Ingrese valor de x");
        int x = Integer.parseInt(Variable);

        double resultado = 0;

        for (int pos = 1; pos < VPF2.length; pos += 2) { // recorre de 2 en 2
            int Exp = VPF2[pos + 1];                      // exponente ya está guardado
            double potencia = Math.pow(x, Exp);
            double multi = VPF2[pos] * potencia;          // coeficiente
            resultado += multi;
        }

        JOptionPane.showMessageDialog(null, "El resultado del polinomio es: " + resultado);
    }

}
   

