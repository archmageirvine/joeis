package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032028 Number of rooted planar trees (n+1 nodes) where any 2 subtrees extending from same node are different.
 * @author Sean A. Irvine
 */
public class A032028 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032028() {
    super(1, Order.CYCLIC, false, 1, new A032027()::a);
  }
}
