package irvine.oeis.a032;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032142 "CFK" (necklace, size, unlabeled) transform of 1,3,5,7...
 * @author Sean A. Irvine
 */
public class A032142 extends DistinctSizeTransform {

  /** Construct the sequence. */
  public A032142() {
    super(Order.CYCLIC, k -> 2 * k - 1);
  }
}
