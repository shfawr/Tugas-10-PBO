
/**
 * Write a description of class SalesItem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;

/**
 * Class yang merepresentasikan item penjualan
 * beserta komentar dari pengguna.
 *
 * @author [Nama Kamu]
 * @version Week 10
 */
public class SalesItem {
    private String itemName;
    private int itemPrice;
    private ArrayList<Comment> commentList;

    public SalesItem(String itemName, int itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
        commentList = new ArrayList<>();
    }

    public String getName() {
        return itemName;
    }

    public int getPrice() {
        return itemPrice;
    }

    public int getCommentCount() {
        return commentList.size();
    }

    public boolean addComment(String author, String text, int rating) {
        if (rating < 0 || rating > 5) {
            return false;
        }

        if (findCommentByAuthor(author) != null) {
            return false;
        }

        commentList.add(new Comment(author, text, rating));
        return true;
    }

    public void deleteComment(int index) {
        if (index >= 0 && index < commentList.size()) {
            commentList.remove(index);
        }
    }

    public void upvote(int index) {
        if (index >= 0 && index < commentList.size()) {
            commentList.get(index).upvote();
        }
    }

    public void downvote(int index) {
        if (index >= 0 && index < commentList.size()) {
            commentList.get(index).downvote();
        }
    }

    public Comment getMostHelpfulComment() {
        if (commentList.isEmpty()) {
            return null;
        }

        Comment best = commentList.get(0);
        for (Comment c : commentList) {
            if (c.getVoteCount() > best.getVoteCount()) {
                best = c;
            }
        }
        return best;
    }

    public Comment findCommentByAuthor(String author) {
        for (Comment c : commentList) {
            if (c.getAuthor().equals(author)) {
                return c;
            }
        }
        return null;
    }

    private String formatPrice(int price) {
        int dollar = price / 100;
        int cent = price % 100;
        return String.format("$%d.%02d", dollar, cent);
    }
}
