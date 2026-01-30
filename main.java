public class main {
   
    public static void main(String[] args) {

        computer c1 = new computer ("Dell", "Intel i5", 8);
        computer c2 = new computer ("HP", "Intel i7", 16);
        computer c3 = new computer ("Apple", "M1", 8);
        computer c4 = new computer ("Lenovo", "AMD Ryzen 5", 12);
        computer c5 = new computer ("Asus", "Intel i3", 4);
        computer c22 = new computer ("Acer", "AMD Ryzen 7", 16);
        computer c6 = new computer ("Acer", "Intel i9", 32);
         nodo n1 = new nodo (c1);
         nodo n2 = new nodo (c2);
         nodo n3 = new nodo (c3);
         nodo n4 = new nodo (c4);
         nodo n5 = new nodo (c5);
         nodo n22 = new nodo (c22);
         nodo n6 = new nodo (c6);
       
           lista l = new lista ();
        l.inserimentoordinato(n1);
        l.inserimentoordinato(n2);
        l.inserimentoordinato(n3);
        l.inserimentoordinato(n4);
        l.inserimentoordinato(n5);
        l.inserimentoordinato(n22);
        l.inserimentoordinato(n6);

       
        System.out.println(l.visita());
       
  
        System.out.println("dopo eliminazione completa");
        l.eliminazionediuncomputer(n6);
        System.out.println(l.visita());

        if(l.lettura(7)== null){
            System.out.println("indice non valido");
        }
        else{
            System.out.println(l.lettura(7));
        }
       
      
       }
    }