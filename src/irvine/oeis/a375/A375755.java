package irvine.oeis.a375;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A375755
 * @author Gregory Morse
 */
public class A375755 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A375755() {
    super(1);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : ALL_DIGITS ^ (1 << previousLeadingDigit());
  }
}
