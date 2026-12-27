package irvine.oeis.a382;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A382401 a(n) is the number formed by removing all copies of the smallest digit of n, or 0 if no digits remain.
 * @author Gregory Morse
 */
public class A382401 extends LambdaSequence {

  /** Construct the sequence. */
  public A382401() {
    super(1, n -> DigitEdits.removeAllOfMinimum(n));
  }
}
