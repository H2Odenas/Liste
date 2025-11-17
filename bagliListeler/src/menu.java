import java.util.Scanner;

public class menu
{
    int data;
    int position;


    public void cagir()
    {

        Scanner input= new Scanner(System.in);

        boolean cıkıs1=true;
        while (cıkıs1)
        {
            System.out.println("LİSTE TÜRÜ SEÇİNİZ:");
            System.out.println("1-TBG");
            System.out.println("2-CBG");
            System.out.println("3-TDBG");
            System.out.println("4-CDBG");
            String karar= input.next();
            switch (karar) {
                case "1"://✅TEK YONLU LİSTE İÇİN DÜZGÜN ÇALIŞIYOR✅
                    TekYonluListe t1 = new TekYonluListe();
                    boolean cıkıs = true;
                    while (cıkıs) {
                        menu2.cagir();
                        String islem = input.next();
                        switch (islem) {

                            case "1":
                                System.out.println("data:");
                                data = input.nextInt();
                                t1.basaEkle(data);

                                break;
                            case "2":
                                System.out.println("data:");
                                data = input.nextInt();
                                t1.sonaEkle(data);
                                break;
                            case "3":

                                t1.bastanSil();
                                break;
                            case "4":
                                t1.sondanSil();

                                break;
                            case "5":
                                System.out.println("                       ");
                                t1.yazdır();
                                System.out.println("                       ");
                                break;
                            case "6":
                                System.out.println("Pozisyon:");
                                position=input.nextInt();
                                System.out.println("data:");
                                data=input.nextInt();
                                t1.arayaEkle(position,data);
                                break;
                            case "7":
                                cıkıs = false;
                                break;

                            default:
                                System.out.println("geçersiz işlem");
                        }
                    }
                    break;
                case "2"://✅CIFT YONLU LİSTE İÇİN DOĞRU ÇALIŞIYOR✅

                    CiftYonluListe c1 = new CiftYonluListe();
                    boolean cıkıs3 = true;
                    while (cıkıs3) {
                        menu2.cagir();
                        String islem = input.next();
                        switch (islem) {
                            case "1":
                                System.out.println("data:");
                                data = input.nextInt();
                                c1.basaEkle(data);
                                break;
                            case "2":
                                System.out.println("data:");
                                data = input.nextInt();
                                c1.sonaEkle(data);
                                break;
                            case "3":

                                c1.bastanSil();

                                break;
                            case "4":
                                c1.sondanSil();

                                break;
                            case "5":
                                System.out.println("                       ");
                                c1.yazdir();
                                System.out.println("                       ");
                                break;
                            case "6":
                                System.out.println("Pozisyon:");
                                position=input.nextInt();
                                System.out.println("data:");
                                data=input.nextInt();
                                c1.arayaEkle(position,data);
                                break;
                            case "7":
                                cıkıs3 = false;
                                break;

                            default:
                                System.out.println("GEÇERSİZ İŞLEM");
                                break;
                        }
                    }

                    break;

                case "3":// ✅TEK YÖNLÜ DAİRESEL İÇİN DÜZGÜN ÇALIŞIYOR✅


                    TekYonluDaireselListe td1 = new TekYonluDaireselListe();
                    boolean cıkıs4 = true;
                    while (cıkıs4) {
                        menu2.cagir();
                        String islem = input.next();
                        switch (islem) {
                            case "1":
                                System.out.println("data:");
                                data = input.nextInt();
                                td1.basaEkle(data);
                                break;
                            case "2":
                                System.out.println("data:");
                                data = input.nextInt();
                                td1.sonaEkle(data);
                                break;
                            case "3":

                                td1.bastanSil();

                                break;
                            case "4":
                                td1.sondanSil();
                                break;
                            case "5":
                                System.out.println("                       ");
                                td1.yazdir();
                                System.out.println("                       ");
                                break;
                            case "7":

                                cıkıs4=false;
                                break;
                            case "6":
                                System.out.println("Pozisyon:");
                                position=input.nextInt();
                                System.out.println("data:");
                                data=input.nextInt();
                                td1.arayaEkle(position,data);
                                break;
                            default:
                                System.out.println("GEÇERSİZ İŞLEM");
                                break;

                        }


                    }
                    break;
                case "4"://✅CİFT YÖNLÜ DAİRESEL İÇİN DÜZGÜN ÇALIŞIYOR✅


                    CiftYonluDaireselListe cd1 = new CiftYonluDaireselListe();
                    boolean cıkıs5 = true;
                    while (cıkıs5) {
                        menu2.cagir();
                        String islem = input.next();
                        switch (islem) {
                            case "1":
                                System.out.println("data:");
                                data = input.nextInt();
                                cd1.basaEkle(data);
                                break;
                            case "2":
                                System.out.println("data:");
                                data = input.nextInt();
                                cd1.sonaEkle(data);
                                break;
                            case "3":

                                cd1.bastanSil();

                                break;
                            case "4":
                                cd1.sondanSil();
                                break;
                            case "5":
                                System.out.println("                       ");
                                cd1.yazdir();
                                System.out.println("                       ");
                                break;
                            case "7":
                                cıkıs5 = false;

                                break;
                            case "6":
                                System.out.println("Pozisyon:");
                                position=input.nextInt();
                                System.out.println("data:");
                                data=input.nextInt();
                                cd1.arayaEkle(position,data);
                                break;
                            default:
                                System.out.println("GEÇERSİZ İŞLEM");
                        }

                    }
                    break;

                case "5":
                    cıkıs1=false;
                    break;
            }
        }

    }

}

class menu2
{

        static void cagir()
        {
            System.out.println("işlem seçiniz");
            System.out.println("1-Başa ekle");
            System.out.println("2-sona ekle");
            System.out.println("3-baştan sil");
            System.out.println("4-sondan sil");
            System.out.println("5-listeyi yazdır");
            System.out.println("6-Araya Ekle");
            System.out.println("7-Geri Dön");


        }

}