package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010743 Shifts 4 places left under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A010743 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010743() {
    super(-1, false, 1, 2, 4, 8);
  }
}
