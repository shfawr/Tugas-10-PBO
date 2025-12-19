
/**
 * Write a description of class Comment here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
/**
 * Class yang merepresentasikan komentar pengguna.
 *
 * @author [Nama Kamu]
 * @version Week 10
 */
public class Comment {
    private String author;
    private String content;
    private int rating;
    private int vote;

    public Comment(String author, String content, int rating) {
        this.author = author;
        this.content = content;
        this.rating = rating;
        this.vote = 0;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public int getRating() {
        return rating;
    }

    public int getVoteCount() {
        return vote;
    }

    public void upvote() {
        vote++;
    }

    public void downvote() {
        vote--;
    }

    public String getDetails() {
        return "Author: " + author +
               "\nRating: " + rating +
               "\nVotes: " + vote +
               "\nComment: " + content;
    }
}
