package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032065 Number of dyslexic planted planar trees with n+1 nodes where any 2 subtrees extending from the same node are different.
 * @author Sean A. Irvine
 */
public class A032065 extends DistinctElementTransform {

  protected A032065(final int shift) {
    super(1, Order.REVERSIBLE, false, shift, null);
  }

  /** Construct the sequence. */
  public A032065() {
    this(1);
  }
}
