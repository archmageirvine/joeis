package irvine.oeis.a342;

import irvine.oeis.base.DigitPairWalk;

/**
 * A342045 When a digit d is odd, the next digit is &lt; d.
 * @author Gregory Morse
 */
public class A342045 extends DigitPairWalk {

  /** Construct the sequence. */
  public A342045() {
    super(1, 0, (a, b) -> (a & 1) == 0 || a > b, d -> d != 1);
  }
}
