package irvine.oeis.a032;

import irvine.oeis.transform.DistinctSizeTransform;

/**
 * A032140 "CFK" (necklace, size, unlabeled) transform of 2,1,1,1...
 * @author Sean A. Irvine
 */
public class A032140 extends DistinctSizeTransform {

  /** Construct the sequence. */
  public A032140() {
    super(Order.CYCLIC, k -> k == 1 ? 2 : 1);
  }
}
