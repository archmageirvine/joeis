package irvine.oeis.a248;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A248025 Lexicographically earliest permutation of the positive integers such that the first digit of a(n+1) is the digital root of a(n).
 * @author Gregory Morse
 */
public class A248025 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A248025() {
    super(1);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : 1 << (1 + previous().subtract(1).mod(9));
  }
}
