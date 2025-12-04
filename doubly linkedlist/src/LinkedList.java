public class LinkedList {
    Node head = null;
    Node tail = null;

    public void addTheFront(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head.prev = newNode;
            head = newNode;

        }
    }
    public void addTheTail(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }
    public void addTheMiddle(int data,int index){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            tail = newNode;
        }

        else if(head != null && index == 0){
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        else{
            int n = 0;
            Node temp = head;
            while (temp != null){
                temp = temp.next;
                n++;
            }
            temp = head;
            if(index > n){
                Node temp2 = tail;
                tail.next = newNode;
                newNode.prev = temp2;
                tail = newNode;
            }
            if(index >= n){
                Node temp2 = tail;
                tail.next = newNode;
                newNode.prev = temp2;
                tail = newNode;
            }
            else{
                int i = 0;
                while (i != index){
                    temp = temp.next;
                    i++;
                }
                newNode.prev = temp.prev;
                temp.prev.next = newNode;
                temp.prev = newNode;
                newNode.next = temp;

            }
        }
    }
    public void removeHead(){
        if(head == null){
            System.out.println("NO deleted element");
        }
        else if(head.next == null){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
            head.prev = null;
        }
    }
    public void removeTail(){
        if(head == null){
            System.out.println("NO deleted element");
        }
        else if(head.next == null){
            head = null;
            tail = null;
        }
        else{
            tail = tail.prev;
            tail.next = null;
        }
    }
    public void removeTheMiddle(int index){
        if(head == null){
            System.out.println("NO deleted element");
        }
        else if(head.next == null && index == 0){
            head = null;
            tail = null;
        }
        else if(head.next != null && index == 0){
            head = head.next;
            head.prev = null;
        }
        else{
            int n = 0;
            Node temp = head;
            while (temp != null){
                temp = temp.next;
                n++;
            }
            temp = head;
            if(index >= (n-1)){
                tail = tail.prev;
                tail.next = null;
            }
            else{
                int i = 0;
                while (i != index){
                    temp = temp.next;
                    i++;
                }
                temp.next.prev = temp.prev;
                temp.prev.next = temp.next;
            }
        }


    }












    public void print(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    public void reversePrint(){
        Node temp = tail;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
}
