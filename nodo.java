public class nodo {

private computer computer;
private nodo next;


    public nodo getNext() {
        return next;
    }

    public void setNext(nodo next) {
        this.next = next;
    }

    public computer getComputer(){
        return computer;
    }

    public void setComputer(computer computer){
        this.computer = computer;
    }




public nodo(computer computer){
    this.computer = computer;
    this.next = null;
}




@Override
public String toString (){
    return computer.toString(); 
}

}