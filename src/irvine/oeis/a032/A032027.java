package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032027 Number of planted planar trees (n+1 nodes) where any 2 subtrees extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032027 extends DistinctElementTransform {

  protected A032027(final int shift) {
    super(1, Order.LINEAR, false, shift, null);
  }

  /** Construct the sequence. */
  public A032027() {
    this(1);
  }
}
