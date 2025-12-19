
/**
 * Write a description of class SalesItemTest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class SalesItemTest {

    private SalesItem item;

    @Before
    public void setUp() {
        item = new SalesItem("Milk Tea", 1250);
    }

    @Test
    public void testGetNameAndPrice() {
        assertEquals("Milk Tea", item.getName());
        assertEquals(1250, item.getPrice());
    }

    @Test
    public void testAddComment() {
        boolean added = item.addComment("Nina", "Nice", 4);
        assertTrue(added);
        assertEquals(1, item.getCommentCount());
    }

    @Test
    public void testDuplicateAuthor() {
        item.addComment("Nina", "Nice", 4);
        boolean addedAgain = item.addComment("Nina", "Again", 5);
        assertFalse(addedAgain);
    }

    @Test
    public void testVoteSystem() {
        item.addComment("Nina", "Nice", 4);
        item.upvote(0);
        item.upvote(0);
        item.downvote(0);

        Comment c = item.findCommentByAuthor("Nina");
        assertEquals(1, c.getVoteCount());
    }
}
