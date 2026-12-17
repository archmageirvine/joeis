package irvine.oeis.a032;

/**
 * A032215 "DFK" (bracelet, size, unlabeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032215 extends A032214 {

  /** Construct the sequence. */
  public A032215() {
    super(Order.BRACELET, k -> k == 1 ? 2 : 1);
  }
}
