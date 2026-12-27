package irvine.oeis.a370;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A370571 Smallest multiple of n that when written in base 10 uses only 0's and 1's and at least one of each.
 * @author Gregory Morse
 */
public class A370571 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A370571() {
    super(1, Mode.ALL_ALLOWED, 0b11, false);
  }
}
