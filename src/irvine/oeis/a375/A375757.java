package irvine.oeis.a375;

import irvine.oeis.GreedyLeadingDigitSequence;

/**
 * A375757 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, n and a(n) have different initial digits.
 * @author Gregory Morse
 */
public class A375757 extends GreedyLeadingDigitSequence {

  /** Construct the sequence. */
  public A375757() {
    super(1);
  }

  @Override
  protected int allowedDigits() {
    return ALL_DIGITS ^ (1 << (index().toString().charAt(0) - '0'));
  }
}
