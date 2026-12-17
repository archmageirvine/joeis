package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010744 Shifts 5 places right under binomial transform.
 * @author Sean A. Irvine
 */
public class A010744 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010744() {
    super(1, true, 1, 1, 1, 1, 1);
  }
}
