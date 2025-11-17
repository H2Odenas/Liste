public class CiftYonluListe
{
    Node head;
    Node tail;
    public void basaEkle(int data)
    { Node newNode= new Node(data);
        if (head==null){head=newNode; tail=newNode;}
        else {
            newNode.next=head;
            head.prev=newNode;
            head=newNode;

        }
    }
    public void sonaEkle(int data)
    {
        Node newNode=new Node(data);
        if (head==null){head=newNode; tail=newNode;}
        else {
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
        }
    }
    public void arayaEkle(int data, int position)
    {
        Node newNode = new Node(data);

        if (head == null || position <= 1) {
            basaEkle(data);
            return;
        }

        Node current = head;
        int index = 1;
        while (current.next != head && index < position - 1) {
            current = current.next;
            index++;
        }

        newNode.next = current.next;
        current.next = newNode;

        if (current == tail) {
            tail = newNode;
        }
    }
    public void bastanSil()
    {
        if (head==null){ System.out.println("LİSTE BOŞ😓");}
        else if(head==tail)
        {   System.out.println(head.data+ " SİLİNDİ");
            head=null;
            tail=null;
        }
        else {
            System.out.println(head.data+ " SİLİNDİ");
            head=head.next;
            head.prev=null;
        }
    }
    public void sondanSil()
    {
        if (head==null)
        {
            System.out.println("LİSTE BOŞ😓");
        }
        else if (head==tail){ System.out.println(head.data+ " SİLİNDİ"); head=null; tail=null;}
        else {
            System.out.println(tail.data+ " SİLİNDİ");
            tail=tail.prev;
            tail.next=null;
        }
    }
    public void yazdir()
    {           // listeyi baştan sona yazdır
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        }
        System.out.println();
    }
}
