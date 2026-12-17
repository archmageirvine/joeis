package irvine.oeis.a032;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032139 "CFK" (necklace, size, unlabeled) transform of 2,2,2,2...
 * @author Sean A. Irvine
 */
public class A032139 extends DistinctSizeTransform {

  /** Construct the sequence. */
  public A032139() {
    super(Order.CYCLIC, k -> 2);
  }
}
