package Polinomios2;


import javax.swing.JOptionPane;

public class Forma1 {

    //atributos
    private int Du, VPF1[];
    private int mayor;

    //metodos
    public Forma1(int mayor) {
        Du = mayor;
        VPF1 = new int[Du + 2];

    }

    //generar getter and setter
    public int[] getVPF1() {
        return VPF1;
    }

    public void setVPF1(int[] VPF1) {
        this.VPF1 = VPF1;
    }

    public int getDu() {
        return Du;
    }

    public void setDu(int du) {
        Du = du;
    }

    //metodos lo que se le puede hacer a los objetos creados por la clase forma1
    public void LlenarPoli(String Vs[]) {

        //para que llene de ceros en los terminos que no existen a la hora de que el usuario ingrese polinomio
        for (int pos = 0; pos <= Du + 1; pos++) {
            VPF1[pos] = 0;
        }

        VPF1[0] = Du; //posicion 0 el grado del mayor

        for (int j = 0; j < Vs.length; j += 2) {
            if (Vs[j] != null && Vs[j + 1] != null) {
                int exp = Integer.parseInt(Vs[j + 1]);
                int coef = Integer.parseInt(Vs[j]);
                VPF1[Du - exp + 1] = Integer.parseInt(Vs[j]); //pasa los datos de vs que lo convertiremos en enteros a VPF1}

            }
        }
    }
    
    public void Ajustar(){
        int cont = 0;
        int tamaño = Du + 1;

        for (int i = 1; i < VPF1.length; i++) {
            if (VPF1[i] == 0) {
                cont++;
            }
        }

        int pos = 1;
        int newDu = tamaño - cont - 1;
        VPF1[0] = newDu;  
        Du = newDu;

        for (int i = 1; i < VPF1.length; i++) {
            if (VPF1[i] != 0) {
                VPF1[pos] = VPF1[i];
                pos++;
            }
        }

        for (int i = pos; i < VPF1.length; i++) {
            VPF1[i] = 0;  // rellena con ceros al final
        }
    }

    public void Sumar() {  //2x^5+5x-3      
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese polinomio para sumar ");
        //casos  
        //pasar de string a numero segundo polinomio 
        //Ahorrar linea de codigo se crea un nuevo objeto que llame casi todo lo de VPF1
        
        Forma1 F2 = new Forma1(polinomios2.GradoMayor(AuxVs));  // crea objeto para realizar nuevas operaciones de nuevo polinomio
        F2.LlenarPoli(AuxVs);                                    // llena su vector haciendo un llamado
        int[] B = F2.getVPF1();                               // saca el vector ya llenado mirando con get
        int GradoB = F2.getDu();                                 // saca el grado mirando con get
        
        //Vs ya esta convertido en llenarpoli VPF1
        
        //Crear tamaño de vector que guardara los resultados 
        int[] C;
        if (VPF1[0] > B[0]) {
            C = new int[VPF1[0] + 2]; //tamaño del vector
            C[0] = VPF1[0]; //grado del nuevo vector
        } else {
            C = new int [B[0] + 2];
            C[0] = B[0];
        }
        int i = 1;
        int Suma = 0;
        int k = 1;
        int p = 1;
    
        while(i <= Du + 1 && p <= GradoB + 1){
            int ExpB =  C[0] - p + 1;
            int ExpVPF1 = Du -i + 1;
            if (ExpB == ExpVPF1) {//Si los exponentes son iguales
                Suma = VPF1[i] + B[p];
                C[k] = Suma;
                i++;
                p++;  
                k++;
            } else if (ExpB > ExpVPF1) { //Si uno de los exponentes es mayor
                C[k] = B[p];
                k++;
                p++;  
            } else {
                C[k] = VPF1[i];
                k++;
                i++;
            }
        }
        
        //terminos que quedan sobrando 
        while (i < VPF1.length) {
            C[k] = VPF1[i];
            i++;
            k++;
        }

        while (p < B.length) {
            C[k] = B[p];
            p++;
            k++;
        }
        
        // PASO 1: Guardar resultado en VPF1
        this.VPF1 = C; //guarda resultados coeficientes
        this.Du = C[0]; //guarda grados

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
    Forma1 F2 = new Forma1(polinomios2.GradoMayor(AuxVs));
    F2.LlenarPoli(AuxVs);
    int[] B = F2.getVPF1();
    int GradoB = F2.getDu();

    // grado resultado = suma de los dos grados
    int GradoR = Du + GradoB;
    int[] C = new int[GradoR + 2];
    C[0] = GradoR;

    // recorre cada termino de B
    for (int p = 1; p <= GradoB + 1; p++) {
        int coefB = B[p];              // coeficiente de B
        int expB  = GradoB - p + 1;   // exponente de B

        // multiplica por cada termino de VPF1
        for (int i = 1; i <= Du + 1; i++) {
            int coefR = VPF1[i] * coefB;        // multiplica coeficientes
            int expR  = (Du - i + 1) + expB;    // suma exponentes

            // calcular posicion en C
            int pos = GradoR - expR + 1;
            C[pos] += coefR;  // suma directa porque la posicion es exacta
        }
    }

    this.VPF1 = C;
    this.Du = GradoR;

    System.out.print("Resultado: ");
    Reconstruir();
    System.out.println();
    for (int j = 0; j < C.length; j++) {
        System.out.print("|" + C[j] + "|");
    }
}

    public void InsertarTermino() {
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese termino a insertar");
        int CoeNuevo = Integer.parseInt(AuxVs[0]);
        int ExpNuevo = Integer.parseInt(AuxVs[1]);

        // caso 1: exponente ya existe o esta dentro del grado actual
        if (ExpNuevo <= Du) {
            for (int m = 1; m < VPF1.length; m++) {
                int ExpVPF1 = Du - m + 1;
                if (ExpVPF1 == ExpNuevo) {
                    if (VPF1[m] == 0) {
                        VPF1[m] = CoeNuevo;
                    } else {
                        VPF1[m] += CoeNuevo;
                    }
                }
            }

            // caso 2: exponente mayor al grado actual
        } else {
            int Nuevo[] = new int[ExpNuevo + 2]; // nuevo vector mas grande
            Nuevo[0] = ExpNuevo;                 // nuevo grado
            Nuevo[1] = CoeNuevo;                 // nuevo coeficiente
            int k = 2;
            for (int l = 1; l < VPF1.length; l++) {
                Nuevo[k] = VPF1[l];              // copia los anteriores
                k++;
            }
            this.VPF1 = Nuevo;  // guarda resultado
            this.Du = ExpNuevo; // actualiza grado
        }

        // mostrar resultado
        System.out.println("El resultado del nuevo polinomio es ");
        Reconstruir();
        System.out.println("\nVector resultado: ");
        for (int i = 0; i < VPF1.length; i++) {
            System.out.print("|" + VPF1[i] + "|");
        }
    }
    public void EliminarTermino(String AuxVs[]) {
     
        //casos para poder eliminar
        //Extraer coeficiente y exponente a numero
        int CoeNuevo = Integer.parseInt(AuxVs[0]);
        int ExpNuevo = Integer.parseInt(AuxVs[1]);

        //casos 
        for(int l = 1; l < VPF1.length; l++){ //si los exponentes son iguales es decir se identifica en el vector
            int ExpVector = Du - l +1;
            if(ExpVector == ExpNuevo){
                VPF1[l] = 0; //como hay que tener orden se pone 0
                
                if(Du == ExpNuevo){ //si el eliminar es el de exponente mayor
                    Ajustar();//llamado del metodo ajustar 
                }
            
            }
        }
        
        //mostrar resultado del nuevo polinomio al eliminar 
        System.out.println("El resultado del nuevo polinomio es ");
        Reconstruir();  //muestra el polinomio mas organizado
        
        //muestra vector 
        System.out.println("\nVector resultado: ");
        for (int i = 0; i < VPF1.length; i++) {
            System.out.print("|" + VPF1[i] + "|");
    }
    }

    public void MostrarForma() {

        for (int pos = 0; pos < VPF1.length; pos++) {
            System.out.print("|" + VPF1[pos] + "|");
        }
        
    }

    public void Reconstruir() {
    for (int pos = 1; pos <= Du + 1; pos++) {
        int Exp = Du - pos + 1;
        String signo = "";
        if (pos > 1 && VPF1[pos] > 0) {
            signo = "+";
        }
        if (VPF1[pos] != 0) {
            if (Exp != 1 && Exp != 0) {
                System.out.print(signo + VPF1[pos] + "x^" + Exp);
            } else if (Exp == 1) {        
                System.out.print(signo + VPF1[pos] + "x");
            } else if (Exp == 0) {        
                System.out.print(signo + VPF1[pos]);
            }
        }
    }
}

    public void Evaluar() {
        String Variable = JOptionPane.showInputDialog("Ingrese valor de x");
        int x = Integer.parseInt(Variable);  //convierte string a int

        double resultado = 0;
        for (int pos = 1; pos <= Du + 1; pos++) {
            int Exp = Du - pos + 1;
            double potencia = Math.pow(x, Exp);
            double multi = VPF1[pos] * potencia;
            resultado += multi;

        }

        JOptionPane.showMessageDialog(null, "El resultado del polinomio es: " + resultado);
    }

}
