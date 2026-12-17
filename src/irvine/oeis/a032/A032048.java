package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032048 Number of dyslexic rooted planar trees with n nodes where any 2 subtrees extending from a node are of different sizes.
 * @author Sean A. Irvine
 */
public class A032048 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032048() {
    super(1, Order.CYCLIC, false, Distinct.SIZES, 1, new A032047()::a);
  }
}
