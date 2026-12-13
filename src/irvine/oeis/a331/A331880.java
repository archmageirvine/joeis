package irvine.oeis.a331;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A331880 Lexicographically earliest sequence of distinct positive integers such that (last digit of a(n)) &gt; (first digit of a(n+1)).
 * @author Gregory Morse
 */
public class A331880 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A331880() {
    super(1, 2, 9);
  }

  @Override
  protected int allowedDigits() {
    return previous() == null ? ALL_DIGITS : (1 << previous().mod(10)) - 1;
  }
}
