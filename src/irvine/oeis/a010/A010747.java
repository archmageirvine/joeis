package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010747 Shifts 6 places left under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A010747 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010747() {
    super(-1, false, 1, 2, 4, 8, 16, 32);
  }
}
