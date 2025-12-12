package h2;

public class H2_main {
    public static void main(String[] args) {
        
        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println(myList);

        myList.insertAfter(45, 4);

        System.out.println(myList);
        
        Node first = myList.getFirst();
        Node last = myList.getLast();
        if (first != null) {
            System.out.println("First value: " + first.value);
        } else {
        System.out.println("List is empty.");
        }

        if (last != null) {
            System.out.println("Last value: " + last.value);
        } else {
            System.out.println("List is empty.");
        }

        int gesuchterWert = 45;
        Node gefunden = myList.findFirst(gesuchterWert); 
        if (gefunden != null) {
            System.out.println(gesuchterWert);
        }
        else {
            System.out.println("Not found");
        }

        myList.delete(45);

        System.out.println(myList);
    }
}
