package irvine.oeis.a032;

import irvine.oeis.transform.DistinctElementTransform;

/**
 * A032019 Doubles (index 2+) under "AGJ" (ordered, elements, labeled) transform.
 * @author Sean A. Irvine
 */
public class A032019 extends DistinctElementTransform {

  /** Construct the sequence. */
  public A032019() {
    super(1, Order.LINEAR, true, 0, null);
  }
}
