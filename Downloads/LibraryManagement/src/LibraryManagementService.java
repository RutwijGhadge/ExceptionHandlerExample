import Models.Book;
import Models.BookOrder;
import Models.BookOrderStatus;
import Models.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LibraryManagementService {
    private final Map<String , List<Book>> bookMap;     //BookName - List<Books>
    private final Map<String , User>userMap;            //userId - user
    private final Map<String, BookOrder>bookOrderMap;  //userName - BookOrder
    private static LibraryManagementService instance;
    private Object lock = new Object();

    public LibraryManagementService(){
        this.bookMap=new HashMap<>();
        this.userMap=new HashMap<>();
        this.bookOrderMap=new HashMap<>();
    }
    private static synchronized LibraryManagementService getInstance(){
       if(instance==null){
           instance=new LibraryManagementService();
       }
       return instance;
    }

    public boolean isUserRegistered(User user){
        return userMap.containsKey(user.getId());
    }

    public void addUser(User user){
        if(!userMap.containsKey(user.getId())){
            userMap.put(user.getId(),user);
            System.out.println("Successfully Added User: "+ user.getId());
        }
    }

    public void listAllUsers(){;
        for(User userEntry : userMap.values()){
            System.out.println(userEntry.toString());
        }
    }

    public void removeUser(String userId){
        if(userMap.containsKey(userId)){
            userMap.remove(userId);
            System.out.println("Removed User with id:"+ userId);
        }else{
            System.out.println("User Does Not Exists.");
        }
    }

    public void addBook(Book book){
        if(bookMap.containsKey(book.getTitle())){
            //already present
            book.setAvailableCopies(book.getAvailableCopies()+1);
            book.setTotalCopies(book.getTotalCopies()+1);
            bookMap.compute(book.getTitle(), (k, booksWithSameTitle) -> booksWithSameTitle);
            System.out.println("Book Copies Updated , Book with Id :"+ book.getId()+" Already present ");
        }else{
            book.setTotalCopies(1);
            book.setAvailableCopies(1);
            List<Book>freshList = new ArrayList<>();
            freshList.add(book);
            bookMap.put(book.getTitle(),freshList);
        }
    }

    public void removeBook(Book book){
        if(bookMap.containsKey(book.getTitle())) { //if the book with the title present a) we have to check the matching details and then delete
            List<Book>books = bookMap.get(book.getTitle());
            for(Book book1 : books){
                if(book.getAuthor().equals(book1.getAuthor()) && book.getPublication_year()==book1.getPublication_year()){
                    books.remove(book1);
                }
            }
            book.setAvailableCopies(book.getAvailableCopies()-1);
            book.setTotalCopies(book.getTotalCopies()-1);
            bookMap.put(book.getTitle(),books);
            //updated copies and removed the required book
        }else {
            System.out.println("Book Not Present in the Library.");
        }
    }


    public void borrowBook(User user , Book book){
        //check the eligibility of user -> isEligibleToBorrowBook
        //Check the book availability
        //create a BookOrder / BookBorrow record
        //check book available to borrow
        if(isEligibleToBorrowBook(user) && isBookAvailableToBorrow(book)){
            BookOrder bookOrder = createBookOrder(user, book);
            bookOrderMap.put(user.getName(),bookOrder); //adding the BookOrder in map
        }
    }

    public boolean isBookAvailableToBorrow(Book book){
        if(bookMap.containsKey(book.getTitle())){
            List<Book>bookList=bookMap.get(book.getTitle());
            for(Book book1 : bookList) {
                if(book1.getAuthor().equals(book.getAuthor()) && book1.getAvailableCopies()>0) {
                    //Update the bookCopies available in the Map
                    book1.setAvailableCopies(book1.getAvailableCopies()-1);
                    bookMapUpdate(bookMap,book1);
                    return true;
                }
            }
        }
        return false;
    }

    public void bookMapUpdate(Map<String,List<Book>>userMap,Book book){
        List<Book>books=userMap.get(book.getTitle());
        books.add(book);
    }

    public BookOrder createBookOrder(User user,Book book){
       return new BookOrder(book, user, BookOrderStatus.BOOKED, LocalDate.now(), LocalDate.now().plusDays(14));
    }

    public boolean isEligibleToBorrowBook(User user){
        if(isUserRegistered(user)){
            //if user is registered then Need to check the below conditions
            // a) if user eligible to borrow Book
            //maximum 2 books user can borrow
            if(user.getCurrentBorrow().size()>2)  //user can borrow
                return false;
            return true;
        }
        System.out.println("User with id: "+ user.getId()+" is not registered, Need to Register the user first.");
        return false;
    }

    public void returnBook(User user,Book book){
        //return a book
        //set the BookOrder to Closed/returned
        //add the current order in BorrowHistory
        BookOrder bookOrder=bookOrderMap.get(user.getName());
        bookOrder.setBookOrderStatus(BookOrderStatus.RETURNED);

        List<BookOrder>currentBookOrders=user.getCurrentBorrow();
        List<BookOrder>pastBookOrders=user.getHistory();

        pastBookOrders.add(bookOrder);
        user.setHistory(pastBookOrders);
        currentBookOrders.remove(bookOrder);
        System.out.println("Book "+book.getTitle() +" Returned by User: "+ user.getName());
    }
}
