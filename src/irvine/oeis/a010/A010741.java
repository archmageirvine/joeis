package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010741 Shifts 3 places left under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A010741 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010741() {
    super(-1, false, 1, 2, 4);
  }
}
