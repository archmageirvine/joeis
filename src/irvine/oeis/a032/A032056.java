package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032056 Shifts left under "BGJ" (reversible, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032056 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032056() {
    super(1, Order.REVERSIBLE, true, 1, null);
  }
}
