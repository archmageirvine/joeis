package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010742 Shifts 4 places right under binomial transform.
 * @author Sean A. Irvine
 */
public class A010742 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010742() {
    super(1, true, 1, 1, 1, 1);
  }
}
