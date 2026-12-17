package irvine.oeis.a032;

/**
 * A032006 "AFK" (ordered, size, unlabeled) transform of 2,1,1,1,...
 * @author Sean A. Irvine
 */
public class A032006 extends A032005 {

  protected A032006(final Order order) {
    super(order, k -> k == 1 ? 2 : 1);
  }

  /** Construct the sequence. */
  public A032006() {
    this(Order.LINEAR);
  }
}
