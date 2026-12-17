package irvine.oeis.a007;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A007476 Shifts 2 places left under binomial transform.
 * @author Sean A. Irvine
 */
public class A007476 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A007476() {
    super(1, false, 1, 1);
  }
}
