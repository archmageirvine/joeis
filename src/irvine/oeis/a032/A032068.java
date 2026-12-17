package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032068 Number of series-reduced dyslexic planted planar trees with n leaves of 2 colors where any 2 subtrees extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032068 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032068() {
    super(1, Order.REVERSIBLE, false, 0, null);
  }
}
