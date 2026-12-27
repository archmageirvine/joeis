package irvine.oeis.a217;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A217578 a(n) is the least multiple of n, greater than n, such that all digits of a(n) are even (resp. odd) if n is even (resp. odd).
 * @author Gregory Morse
 */
public class A217578 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A217578() {
    super(1, Mode.ANY, 0b1111111111, true);
  }

  @Override
  protected int allowed(final int n) {
    return (n & 1) == 0 ? 0b0101010101 : 0b1010101010;
  }
}
