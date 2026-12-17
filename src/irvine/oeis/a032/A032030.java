package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032030 Number of series-reduced planted planar trees with n leaves of 2 colors where any 2 subtrees extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032030 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032030() {
    super(1, Order.LINEAR, false, 0, null);
  }
}
