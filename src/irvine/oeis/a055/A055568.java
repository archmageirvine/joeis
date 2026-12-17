package irvine.oeis.a055;

import irvine.oeis.base.DigitSumPowers;

/**
 * A055568 Numbers not greater than the sum of digits of their squares.
 * @author Georg Fischer, Gregory Morse
 */
public class A055568 extends DigitSumPowers {

  /** Construct the sequence. */
  public A055568() {
    super(1, 2, Output.AT_LEAST);
  }
}
