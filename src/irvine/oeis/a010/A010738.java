package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010738 Shifts 2 places right under binomial transform.
 * @author Sean A. Irvine
 */
public class A010738 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010738() {
    super(1, true, 1, 1);
  }
}
