package irvine.oeis.a262;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A262037 Replace the second half of digits of n with the first half in reverse order.
 * @author Gregory Morse
 */
public class A262037 extends LambdaSequence {

  /** Construct the sequence. */
  public A262037() {
    super(0, DigitEdits::mirrorFirst);
  }
}
