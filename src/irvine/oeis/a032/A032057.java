package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032057 Doubles (index 2+) under "BGJ" (reversible, element, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032057 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032057() {
    super(1, Order.REVERSIBLE, true, 0, null);
  }
}
