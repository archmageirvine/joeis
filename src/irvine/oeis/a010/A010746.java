package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010746 Shifts 6 places right under binomial transform.
 * @author Sean A. Irvine
 */
public class A010746 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010746() {
    super(1, true, 1, 1, 1, 1, 1, 1);
  }
}
