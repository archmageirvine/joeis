package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032213 Shifts left under "DFJ" (bracelet, size, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032213 extends DistinctElementTransform {

  protected A032213(final Distinct distinct, final int shift) {
    super(1, Order.BRACELET, true, distinct, shift, null);
  }

  /** Construct the sequence. */
  public A032213() {
    this(Distinct.SIZES, 1);
  }
}
