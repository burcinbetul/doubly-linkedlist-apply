//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.addTheFront(20);
        ll.addTheFront(30);
        ll.addTheFront(40);
        ll.addTheFront(50);
        ll.addTheFront(60);
        ll.print();
        ll.addTheTail(10);
        ll.print();
        ll.addTheMiddle(55,1);
        ll.print();
        ll.addTheMiddle(5,7);
        ll.print();
        ll.reversePrint();

        /*60 50 40 30 20
         60 50 40 30 20 10
         60 55 50 40 30 20 10
         60 55 50 40 30 20 10 5
         5 10 20 30 40 50 55 60 */
        ll.removeHead();
        ll.print();
        ll.removeTail();
        ll.print();
        ll.removeTheMiddle(3);
        ll.print();
        ll.removeTheMiddle(4);
        ll.print();
        /*55 50 40 30 20 10 5
         55 50 40 30 20 10
         55 50 40 20 10
         55 50 40 20 */

    }
}