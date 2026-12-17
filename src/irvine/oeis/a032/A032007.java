package irvine.oeis.a032;

/**
 * A032007 "AFK" (ordered, size, unlabeled) transform of 1,2,3,4,...
 * @author Sean A. Irvine
 */
public class A032007 extends A032005 {

  protected A032007(final Order order) {
    super(order, k -> k);
  }

  /** Construct the sequence. */
  public A032007() {
    this(Order.LINEAR);
  }
}
