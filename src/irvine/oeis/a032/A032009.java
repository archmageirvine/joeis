package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032009 Number of planted planar trees (n+1 nodes) where any 2 subtrees extending from the same node have a different number of nodes.
 * @author Sean A. Irvine
 */
public class A032009 extends DistinctElementTransform {

  protected A032009(final Order order) {
    super(1, order, false, Distinct.SIZES, 1, null);
  }

  /** Construct the sequence. */
  public A032009() {
    this(Order.LINEAR);
  }
}
