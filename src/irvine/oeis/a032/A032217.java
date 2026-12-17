package irvine.oeis.a032;

/**
 * A032217 "DFK" (bracelet, size, unlabeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032217 extends A032214 {

  /** Construct the sequence. */
  public A032217() {
    super(Order.BRACELET, k -> 2 * k - 1);
  }
}
