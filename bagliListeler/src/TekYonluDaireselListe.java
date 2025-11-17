public class TekYonluDaireselListe
{
     Node head;
    Node tail;

    public void basaEkle(int data)
    { Node newNode= new Node(data);
        if (head==null)
        {
            head=newNode;
            tail=newNode;
            head.next=tail;



        }
        else {
            newNode.next=head;
            tail.next=newNode;
            head=newNode;

        }

    }
    public void sonaEkle(int data)
    { Node newNode=new Node(data);
        if (head==null)
        {
            head=newNode;
            tail=newNode;
            head.next=tail;



        }
        else
        {
            newNode.next=head;
            tail.next=newNode;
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
        if (head == null) {
            System.out.println("LİSTE BOŞ😓");
        }
        else if (head==tail)
        {
            System.out.println(head.data+" SİLİNDİ");
            head=tail=null;


        }
        else{

            Node silinicek=head;
            System.out.println(silinicek.data+" SİLİNDİ");
            head=head.next;
            tail.next=head;
            silinicek.next=silinicek.prev=null;
        }
    }
    public void sondanSil()
    {
        if (head == null) {
            System.out.println("LİSTE BOŞ😓");
        } else if (head == tail) {
            System.out.println(head.data+" SİLİNDİ");
            head = tail = null;

        }  else if (head.next == tail)
        {
            System.out.println(tail.data+" SİLİNDİ");
            tail=head;
            tail.next=head;

        }

        else {
            System.out.println(tail.data+" SİLİNDİ");
            Node current= head;
            while (current.next!=tail)
            {
                current=current.next;

            }

            tail=current;
            tail.next=head;



        }
    }
    public void yazdir()
    {
        if (head == null) {
            System.out.println("Liste boş 😓");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        } while (temp != head); // başa dönene kadar devam et
        System.out.println();
        System.out.println("HEAD:"+head.data);
        System.out.println("TAİL:"+tail.data);
        System.out.println();

    }

}

