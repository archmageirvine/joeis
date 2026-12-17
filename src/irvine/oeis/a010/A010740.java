package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010740 Shifts 3 places right under binomial transform.
 * @author Sean A. Irvine
 */
public class A010740 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010740() {
    super(1, true, 1, 1, 1);
  }
}
