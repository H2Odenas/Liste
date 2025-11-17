public class TekYonluListe

    {
        Node head;

        public void basaEkle(int data)
        {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
            }
            else {
                newNode.next = head;
                head = newNode;
            }
        }
        public void sonaEkle(int data)
        {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
            } else {
                Node current = head;
                while (current.next != null) {
                    current= current.next ;
                }
                current.next = newNode;
            }
        }
        public void arayaEkle(int position,int data)
        {

            Node newNode=new Node(data);
            if (position <= 1 || head == null) { // başa ekleme
                newNode.next = head;
                head = newNode;
                return;
            }

            Node current = head;
            int index = 1;
            while (current.next != null && index < position - 1) {
                current = current.next;
                index++;
            }

            newNode.next = current.next;
            current.next = newNode;

        }
        public void bastanSil()
        {
            if (head == null) {
                System.out.println("LİSTE BOŞ😓");
            } else {
                System.out.println(head.data+ " SİLİNDİ");
                Node current = head;
                head = head.next;
                current.next = null; //eski düğümün listeden tamamen ayrılması için

            }
        }
        public void sondanSil()
        {
            if (head == null) {
                System.out.println("LİSTE BOŞ😓");
            } else if (head.next == null) {
                System.out.println(head.data+ " SİLİNDİ");
                head = null;
            } else {
                Node current = head;
                while (current.next.next != null) {
                    current = current.next;
                }
                System.out.println((current.next).data+ " SİLİNDİ");
                current.next = null;
            }
        }
        public void yazdır()
        {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " → ");
                temp = temp.next;
            }
            System.out.println();
        }



    }


