package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032066 Number of dyslexic rooted planar trees with n nodes where any 2 subtrees extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032066 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032066() {
    super(1, Order.CYCLIC, false, 1, new A032065()::a);
  }
}
