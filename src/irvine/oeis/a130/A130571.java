package irvine.oeis.a130;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A130571
 * @author Gregory Morse
 */
public class A130571 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A130571() {
    super(0);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : ALL_DIGITS ^ (1 << previous().mod(10));
  }
}
