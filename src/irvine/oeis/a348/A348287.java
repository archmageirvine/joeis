package irvine.oeis.a348;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A348287 Arrange nonzero digits of n in increasing order then append the zeros.
 * @author Gregory Morse
 */
public class A348287 extends LambdaSequence {

  /** Construct the sequence. */
  public A348287() {
    super(0, DigitEdits::sortZeroLast);
  }
}
