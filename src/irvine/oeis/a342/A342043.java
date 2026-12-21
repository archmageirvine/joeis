package irvine.oeis.a342;

import irvine.oeis.base.DigitPairWalk;

/**
 * A342043 When a digit d is even, the next digit is &lt; d.
 * @author Gregory Morse
 */
public class A342043 extends DigitPairWalk {

  /** Construct the sequence. */
  public A342043() {
    super(1, 1, (a, b) -> (a & 1) != 0 || a > b, d -> d != 0);
  }
}
