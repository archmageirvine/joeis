package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032004 Shifts left under "AFJ" (ordered, size, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032004 extends DistinctElementTransform {

  protected A032004(final Order order, final Distinct distinct) {
    super(1, order, true, distinct, 1, null);
  }

  /** Construct the sequence. */
  public A032004() {
    this(Order.LINEAR, Distinct.SIZES);
  }
}
