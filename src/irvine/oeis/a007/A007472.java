package irvine.oeis.a007;

import irvine.oeis.transform.BinomialShiftSequence;

/**
 * A007472 Shifts 2 places left when binomial transform is applied twice with a(0) = a(1) = 1.
 * @author Sean A. Irvine
 */
public class A007472 extends BinomialShiftSequence {

  /** Construct the sequence. */
  public A007472() {
    super(2, false, 1, 1);
  }
}
