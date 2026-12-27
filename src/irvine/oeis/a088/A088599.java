package irvine.oeis.a088;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A088599 Smallest multiple of n using only one nonzero digit.
 * @author Gregory Morse
 */
public class A088599 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A088599() {
    super(1, Mode.SINGLE_NONZERO);
  }
}
