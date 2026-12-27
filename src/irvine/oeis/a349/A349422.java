package irvine.oeis.a349;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A349422 Replace each decimal digit d of n with the digit that is d steps to the left of d. Interpret the digits of n as a cycle: one step to the left from the first digit is considered to be the last.
 * @author Gregory Morse
 */
public class A349422 extends LambdaSequence {

  /** Construct the sequence. */
  public A349422() {
    super(0, n -> DigitEdits.circularSubstitution(n, false));
  }
}
