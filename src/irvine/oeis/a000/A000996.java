package irvine.oeis.a000;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A000996 Shifts 3 places left under binomial transform.
 * @author Sean A. Irvine
 */
public class A000996 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A000996() {
    super(1, false, 1, 0, 0);
  }
}
