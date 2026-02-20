public class Main_problem1 {
    public static void main(String[] args){
        LibraryBook book1=new LibraryBook("Cats", "Zulfiya", 666);
        LibraryBook book2=new LibraryBook();
        book2.setBookTitle("mystery cats");
        book2.setAuthor("Joan");
        book2.setPages(-100); //invalid value
        System.out.println(book1);
        System.out.println(book2);
    }
}
