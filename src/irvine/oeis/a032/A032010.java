package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032010 Number of rooted planar trees where any 2 subtrees extending from same node have a different number of nodes.
 * @author Sean A. Irvine
 */
public class A032010 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032010() {
    super(1, Order.CYCLIC, false, Distinct.SIZES, 1, new A032009()::a);
  }
}
