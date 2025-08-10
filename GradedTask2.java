import java.util.Scanner;
class Book{
    private String author;
    private String chapters[];

    public Book() {
        chapters = new String[100];
    }

    public Book(String author, String[] chapters) {
        this.author = author;
        this.chapters = chapters;
    }

    void setArray(String [] arr){
        for(int i = 0 ; i < arr.length ; i++){
            this.chapters[i] = arr[i];
        }
    }

    int getChapterCount(){
        int count = 0;
        for(String name : this.chapters){
            if(name != null){
                count++;
            }
        }
        return count;
    }

    void setAuthor(String name){
        this.author = name;
    }

    String getAuthor(){
        return this.author;
    }

    boolean compareAuthors(Book b1){
        if(this.author.equalsIgnoreCase(b1.author)){
            return true;
        }
        else{
            return false;
        }
    }

    static Book compareChapters(Book b1,Book b2){
        if(b1.getChapterCount() > b2.getChapterCount()){
           return b1; 
        }
        else{
            return b2;
        }
    }

}

public class GradedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book();

        System.out.println("Enter the name of the Author for the first book :");
        String name = sc.next();
        b1.setAuthor(name);

        System.out.println("Enter the number of chapters for the first book : ");
        int num = sc.nextInt();
        
        String [] chapters = new String [num];
        for(int i = 0 ; i < chapters.length ; i++){
            System.out.println("Enter name of chapter " + (i + 1));
            chapters[i] = sc.next();
        }
        b1.setArray(chapters);

        System.out.println("Enter name of the Author of the 2nd Book : ");
        name = sc.next();

        System.out.println("Enter number of chapters for the second book : ");
        num = sc.nextInt();

        chapters = new String[num];

        for(int i = 0 ; i < chapters.length ; i++){
            System.out.println("Enter name of chapter " + (i+1));
            chapters[i] = sc.next();
        }
        Book b2 = new Book(name,chapters);

        if(b1.compareAuthors(b2) == true){
            System.out.println("Both Books have same Authors");
        }
        else{
            System.out.println("Books have different Authors ");
        }

        if(Book.compareChapters(b1,b2) == b1){
            System.out.println("The Book With greater chapters is Written By : " + b1.getAuthor());
        }
        else{
            System.out.println("The Book With greater chapters is Written By : " + b2.getAuthor());
        }
    }    
}
