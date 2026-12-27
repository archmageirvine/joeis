package irvine.oeis.a340;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A340184 n with the rightmost occurrence of the smallest digit of n deleted.
 * @author Gregory Morse
 */
public class A340184 extends LambdaSequence {

  /** Construct the sequence. */
  public A340184() {
    super(0, n -> DigitEdits.removeRightmostMinimum(n));
  }
}
