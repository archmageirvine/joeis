package irvine.oeis.a348;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A348179 Replace each decimal digit d of n with the digit that is d steps to the right of d. Interpret the digits of n as a cycle: one step to the right from the last digit is considered to be the first.
 * @author Gregory Morse
 */
public class A348179 extends LambdaSequence {

  /** Construct the sequence. */
  public A348179() {
    super(0, n -> DigitEdits.circularSubstitution(n, true));
  }
}
