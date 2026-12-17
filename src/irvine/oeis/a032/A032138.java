package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032138 Shifts left under "CFJ" (necklace, size, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032138 extends DistinctElementTransform {

  protected A032138(final Distinct distinct, final int shift) {
    super(1, Order.CYCLIC, true, distinct, shift, null);
  }

  /** Construct the sequence. */
  public A032138() {
    this(Distinct.SIZES, 1);
  }
}
