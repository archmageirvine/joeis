package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010739 Shifts 2 places left under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A010739 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010739() {
    super(-1, false, 1, 2);
  }
}
