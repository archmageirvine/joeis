package irvine.oeis.a032;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032141 "CFK" (necklace, size, unlabeled) transform of 1,2,3,4...
 * @author Sean A. Irvine
 */
public class A032141 extends DistinctSizeTransform {

  /** Construct the sequence. */
  public A032141() {
    super(Order.CYCLIC, k -> k);
  }
}
