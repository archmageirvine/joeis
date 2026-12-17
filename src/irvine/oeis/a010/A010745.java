package irvine.oeis.a010;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A010745 Shifts 5 places left under inverse binomial transform.
 * @author Sean A. Irvine
 */
public class A010745 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A010745() {
    super(-1, false, 1, 2, 4, 8, 16);
  }
}
