package irvine.oeis.a032;

/**
 * A032216 "DFK" (bracelet, size, unlabeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032216 extends A032214 {

  /** Construct the sequence. */
  public A032216() {
    super(Order.BRACELET, k -> k);
  }
}
