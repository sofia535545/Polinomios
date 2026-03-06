
package Polinomios2;

import javax.swing.JOptionPane;

public class Forma3 {
    //atributos
    private Nodo Cabeza;

    //constructor
    public Forma3() {
        Cabeza = null;
    }

    //getter and setter
    public Nodo getCabeza() {
        return Cabeza;
    }

    public void setCabeza(Nodo cabeza) {
        Cabeza = cabeza;
    }

    public void InsertarFinal(int Coe, int Exp)
    {
        Nodo p = Cabeza;
        Nodo x = new Nodo(Coe, Exp);

        if(Cabeza == null)
        {
            Cabeza = x;
        }
        else
        {
            //sino le pone los parentesis no se vale ya que es un metodo
            while(p.getLiga() != null)
            {
                p = p.getLiga();
            }
            p.setLiga(x);
        }
    }
    public void LlenarPoli(String Vs[]){
        int j = 0;
        for (int i = 0; i < Vs.length; i += 2) {//Recorre par para saber donde estan los coeficientes
        if (Vs[i] != null && Vs[i+1] != null) { //verificar que no esten vacios

            int coe = Integer.parseInt(Vs[i]);   // saca el dato
            int exp = Integer.parseInt(Vs[i+1]); // saca el dato avanza una posicion para sacar el exponente

            InsertarFinal(coe, exp); // le manda los datos a InsertarFinal
        }
    }
    }
    
    
    public void Sumar() {  //2x^5+5x-3
        //convertir el segundo polinomio a lista 
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese polinomio para sumar");
        Forma3 F2 = new Forma3(); 
        F2.LlenarPoli(AuxVs);  // F2 ya es una lista enlazada
        //casos  
        Nodo p = this.Cabeza; //recorre F3 el primer dato del usuario
        Nodo q = F2.getCabeza(); //recorre F2 nuevo dato del usuario
      
        
        Forma3 x = new Forma3(); //crear nodo con la estructura de forma 3
                
           while (p != null && q != null) {
            if (p.getExp() == q.getExp()) {
                int sumaCoe = p.getCoe() + q.getCoe(); // suma los coeficientes
                int mismoExp = p.getExp();             // el exponente es el mismo

                x.InsertarFinal(sumaCoe, mismoExp); // guarda en la nueva lista

                p = p.getLiga(); // avanza P
                q = q.getLiga(); // avanza q
                
            } else if (p.getExp() > q.getExp()) {
                x.InsertarFinal(p.getCoe(), p.getExp()); // copia término de P

                p = p.getLiga(); // P avanza
                // q NO avanza espera su turno
            } else {
                x.InsertarFinal(q.getCoe(), q.getExp()); // copia término de P

                q = q.getLiga(); // q avanza
            }
        }
        
        //terminos que quedan sobrando 
        while (p != null) {
            x.InsertarFinal(p.getCoe(), p.getExp()); 
                p = p.getLiga(); // P avanza
        }

        while (q != null) {
            x.InsertarFinal(q.getCoe(), q.getExp()); 
              q = q.getLiga(); 
        }
        
        this.Cabeza = x.getCabeza(); // la lista original ahora apunta al resultado

        // PASO 1, mostrar polinomio        
        System.out.print("\nResultado de la suma en polinomio: ");
        Reconstruir(); //Llamada de reconstruir para que lo muestre el resultado en polinomio
        System.out.println(); //salto de linea
        
        //Paso 2,  mostrar lista
        Nodo r = x.getCabeza();
        System.out.print("\nResultado en forma de lista enlazada: ");
        while (r != null) {
            System.out.print("[" + r.getCoe() + "|" + r.getExp() + "]");           
            r = r.getLiga(); //recorre            
        }

    }

    public void Multiplicar() {
    String AuxVs[] = polinomios2.ConstruirPoli("Ingrese polinomio para multiplicar");
    Forma3 F2 = new Forma3();
    F2.LlenarPoli(AuxVs);

    Forma3 resultado = new Forma3(); // lista donde se guarda

    // recorre cada nodo de P2
    Nodo q = F2.getCabeza();
    while (q != null) {

        // multiplica por cada nodo de P1
        Nodo p = this.Cabeza;
        while (p != null) {
            int coefR = p.getCoe() * q.getCoe(); // multiplica coeficientes
            int expR  = p.getExp() + q.getExp(); // suma exponentes

            // busca en resultado si ese exponente ya existe
            Nodo r = resultado.getCabeza();
            while (r != null && r.getExp() != expR) {
                r = r.getLiga();
            }

            if (r != null) {           // lo encontro → suma
                r.setCoe(r.getCoe() + coefR);
            } else {                   // no lo encontro → inserta
                resultado.InsertarFinal(coefR, expR);
            }

            p = p.getLiga();
        }
        q = q.getLiga();
    }

    this.Cabeza = resultado.getCabeza();

    System.out.print("Resultado: ");
    Reconstruir();
    System.out.println();
    Nodo r = Cabeza;
    while (r != null) {
        System.out.print("[" + r.getCoe() + "|" + r.getExp() + "]");
        r = r.getLiga();
    }
}

    public void InsertarTermino() {
        String AuxVs[] = polinomios2.ConstruirPoli("Ingrese termino a insertar");
        //casos para poder insertar
        //Extraer coeficiente y exponente a numero
        int CoeNuevo = Integer.parseInt(AuxVs[0]);
        int ExpNuevo = Integer.parseInt(AuxVs[1]);
        
        Nodo x = new Nodo(CoeNuevo, ExpNuevo); //crear nodo 

        //casos 
        //Si la lista esta vacia o el exponente nuevo es mayor a mi cabeza
        if(Cabeza == null || ExpNuevo > Cabeza.getExp()){
            x.setLiga(Cabeza);
            Cabeza = x;
        }else if(Cabeza.getExp() == ExpNuevo){ //la cabeza tiene el mismo exponente 
            Cabeza.setCoe(Cabeza.getCoe() + CoeNuevo);
        }else{
            Nodo q = Cabeza;
            Nodo p = Cabeza.getLiga();
            
            while (p != null && ExpNuevo < p.getExp()) {
                q = p;              //q avanza
                p = p.getLiga();
        }
            if (p != null && p.getExp() == ExpNuevo) {
                p.setCoe(p.getCoe() + CoeNuevo);
            } else {
                x.setLiga(p);
                q.setLiga(x);
            }
        }
        
        //mostrar resultado de la nueva lista al eliminar 
        System.out.println("El resultado del nuevo polinomio es ");
        Reconstruir();  //muestra el polinomio mas organizado
        
        //muestra lista
        Nodo r = Cabeza;
        System.out.println("\nlista resultado: ");
        while (r != null) {
            System.out.print("[" + r.getCoe() + "|" + r.getExp() + "]");           
            r = r.getLiga(); //recorre            
        }
    }

    public void EliminarTermino(String AuxVs[]) {
        
        //casos para poder eliminar
        //Extraer coeficiente y exponente a numero
        //llamado de construir poli para que guarde string        
        int ExpNuevo = Integer.parseInt(AuxVs[1]);

        //casos            
        // Caso 1: Eliminar mi cabeza
        if (Cabeza != null && Cabeza.getExp() == ExpNuevo) {
            Cabeza = Cabeza.getLiga();
        } else {
            // Caso 2: Eliminar en posiciones dentro de la lista
            Nodo q = Cabeza;
            Nodo p = Cabeza.getLiga();

            while (p != null) {
                if (p.getExp() == ExpNuevo) {
                    q.setLiga(p.getLiga()); //  //q le dice a p que muestre de quien estaba enlzado para el cambiar su liga
                } else {
                    q = p;                  //q avanza
                }
                p = p.getLiga();            //p siempre avanza
            }
        }
        
        
        //mostrar resultado del nuevo polinomio al eliminar 
        System.out.println("El resultado del nuevo polinomio es ");
        Reconstruir();  //muestra el polinomio mas organizado
        
        //muestra lista
        Nodo r = Cabeza;
        System.out.println("\nlista resultado: ");
        while (r != null) {
            System.out.print("[" + r.getCoe() + "|" + r.getExp() + "]");           
            r = r.getLiga(); //recorre            
        }
        
    }

    public void MostrarForma() {
        Nodo p = Cabeza;//se posiciona en el inicio de la lista
     
        while (p != null) {
            System.out.print("[" + p.getCoe() + "|" + p.getExp() + "]");           
            p = p.getLiga(); //recorre    
        }        
    }

    public void Reconstruir() {
        Nodo p = Cabeza;//se posiciona en el inicio de la lista
     
        while (p != null) {
            String signo = "";

            if (p.getCoe() > 0) {
                signo = "+";
            }

            if (p.getCoe() != 0) {
                if (p.getExp() != 1 && p.getExp() != 0) {
                    System.out.print(signo + p.getCoe() + "x^" + p.getExp());
                }

            }

            if (p.getExp() == 1) {
                System.out.print(signo + p.getCoe() + "x");
            }

            if (p.getExp() == 0) {
                System.out.print(signo + p.getCoe());
            }
            
            p = p.getLiga(); //recorre
        }

    }

    public void Evaluar() {
        String Variable = JOptionPane.showInputDialog("Ingrese valor de x");
        int x = Integer.parseInt(Variable);  //convierte string a int

        double resultado = 0;
        Nodo p = Cabeza;//se posiciona en el inicio de la lista
     
        while (p != null) {            
            double potencia = Math.pow(x, p.getExp());
            double multi = p.getCoe() * potencia;
            resultado += multi;
            
            p = p.getLiga(); //recorre

        }

        JOptionPane.showMessageDialog(null, "El resultado del polinomio es: " + resultado);
    }

}


