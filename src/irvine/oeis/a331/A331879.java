package irvine.oeis.a331;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A331879 Lexicographically earliest sequence of distinct positive integers such that (last digit of a(n)) &lt; (first digit of a(n+1)).
 * @author Gregory Morse
 */
public class A331879 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A331879() {
    super(1, 0, 8);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : ALL_DIGITS ^ ((1 << (previous().mod(10) + 1)) - 1);
  }
}
