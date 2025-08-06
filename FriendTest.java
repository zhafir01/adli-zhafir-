//Driver class
public class FriendTest {
     public static void main(String[] args) {
        //mebuat objek
       Friend habib = new Friend("habib", 14, "wong sukses", "main game");
       habib.print();
        Friend rahman = new Friend("rahman", 15, "keja di luar negeri", "olahraga");
         rahman.print();
        Friend rohman = new Friend("rahman", 15, "web designer", "jogging");
        rohman.print();
        Friend elzhar = new Friend("elzhar", 16, "web developer", "memasak");
        elzhar.print();
        Friend intan = new Friend("intan", 15, "dokter", "membaca komik");
        intan.print();
}
}