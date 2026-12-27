package irvine.oeis.a191;

import irvine.oeis.base.DigitConstrainedMultiple;

/**
 * A191895 Smallest multiple of n whose factorial digit sum equals n.
 * @author Gregory Morse
 */
public class A191895 extends DigitConstrainedMultiple {

  /** Construct the sequence. */
  public A191895() {
    super(1, Mode.FACTORIAL);
  }
}
