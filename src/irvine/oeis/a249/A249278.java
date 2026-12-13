package irvine.oeis.a249;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A249278 Lexicographically earliest permutation of the nonnegative integers such that the parity of the first digit of a(n+1) equals that of a(n)'s last digit.
 * @author Gregory Morse
 */
public class A249278 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A249278() {
    this(0);
  }

  /**
   * Construct the sequence starting at 0 or 1.
   * @param offset offset and smallest eligible integer
   */
  protected A249278(final int offset) {
    super(offset);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : 0b0101010101 << previous().mod(2);
  }
}
