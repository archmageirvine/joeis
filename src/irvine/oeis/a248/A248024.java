package irvine.oeis.a248;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A248024 Lexicographically earliest permutation of the positive integers such that the first digit of a(n+1) divides a(n).
 * @author Gregory Morse
 */
public class A248024 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A248024() {
    super(1);
  }

  @Override
  protected int allowedDigits() {
    if (previous() == null) {
      return ALL_DIGITS;
    }
    int mask = 0;
    for (int d = 1; d <= 9; ++d) {
      if (previous().mod(d) == 0) {
        mask |= 1 << d;
      }
    }
    return mask;
  }
}
