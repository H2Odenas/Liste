public class CiftYonluDaireselListe

    {
        Node head;
        Node tail;
        public void basaEkle(int data)
        {   Node newNode= new Node(data);
            if (head==null)
            {
                head=newNode;
                tail=newNode;
                head.next = head.prev = head;

            }
            else
            {    newNode.next=head;
                newNode.prev=tail;
                head.prev=newNode;
                tail.next=newNode;
                head=newNode;
            }

        }
        public void sonaEkle(int data)
        {
            Node newNode= new Node(data);
            if (head==null)
            {
                head=newNode;
                tail=newNode;
                head.next = head.prev = head;

            }
            else
            {
                tail.next=newNode;
                newNode.next=head;
                newNode.prev=tail;
                tail=newNode;
                head.prev=newNode;
            }
        }
        public void arayaEkle(int data, int position) {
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
        newNode.prev = current;
        current.next.prev = newNode;
        current.next = newNode;

        if (current == tail) { // sona ekleme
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
                System.out.println(head.data+ " SİLİNDİ");
                head=tail=null;

            }
            else
            {
                System.out.println(head.data+ " SİLİNDİ");
                Node silinecek=head;
                head=head.next;
                tail.next=head;
                head.prev=tail;
                silinecek.next=silinecek.prev=null;
            }

        }
        public void sondanSil()
        {
            if (head == null) {
                System.out.println("LİSTE BOŞ😓");
            }
            else if (head==tail)
            {
                System.out.println(head.data+" SİLİNDİ");
                head=tail=null;

            }
            else
            {
                System.out.println(tail.data+" SİLİNDİ");
                Node silinicek=tail;
                tail=tail.prev;
                head.prev=tail;
                tail.next=head;
                silinicek.next=silinicek.prev=null;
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
            } while (temp != head);
            System.out.println("BAŞA DÖNÜYOR");
            System.out.println();
        }

    }


