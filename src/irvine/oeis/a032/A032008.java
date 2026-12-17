package irvine.oeis.a032;

/**
 * A032008 "AFK" (ordered, size, unlabeled) transform of 1,3,5,7,...
 * @author Sean A. Irvine
 */
public class A032008 extends A032005 {

  protected A032008(final Order order) {
    super(order, k -> 2 * k - 1);
  }

  /** Construct the sequence. */
  public A032008() {
    this(Order.LINEAR);
  }
}
