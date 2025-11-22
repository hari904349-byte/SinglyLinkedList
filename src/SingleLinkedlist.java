public class SingleLinkedlist{
    Node head;
    Node tail;
    SingleLinkedlist(){
        head=null;
    }
    public class Node {
        int value;
        Node next;
        int size=0;
        Node(int val){
            value=val;
            next=null;
            size++;
        }
    }

    public void insertAtBegginning(int data){
        Node n=new Node(data);
        if(head==null){
            head=n;
        }else{
            n.next=head;
            head=n;
        }
    }

    public void display(){
        Node temp=head;
        if(head == null){
            System.out.println("There is no linked list exists");
        }
        while(temp !=null){
            System.out.print(temp.value+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public void insertAtposition(int pos,int val){
        Node n=new Node(val);
        Node temp=head;
        for(int i=0;i<pos-1;i++){
            temp=temp.next;
        }
        n.next=temp.next;
        temp.next=n;
    }

    public void deleteatposition(int index){
        if(index==0){
            deleteatbegining();
            return;
        }
        Node temp=head;
        Node prev=null;
        if(head!=null) {
            for (int i = 0; i < index; i++) {
                prev = temp;
                temp = temp.next;
            }
            prev.next = temp.next;
        }
        else{
            throw new NullPointerException("There is no Element to delete");
        }
    }

    public void deleteatbegining(){
        head=head.next;
    }

    public int search(int value){
        Node temp=head;
        int count=0;
        while(temp!=null){
            if(temp.value==value){
               return count;
            }else {count++;}

            temp=temp.next;

        }
        return count;

    }

    public int getdata(int index){
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.value;
    }

    public void update(int index, int val){
        Node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        temp.value=val;
    }

    public void deleteall(){
        head=null;
        System.out.println("Deleted successfully");
    }

}


