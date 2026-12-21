package irvine.oeis.a342;

import irvine.oeis.base.DigitPairWalk;

/**
 * A342044 When a digit d is odd, the next digit is &gt; d.
 * @author Gregory Morse
 */
public class A342044 extends DigitPairWalk {

  /** Construct the sequence. */
  public A342044() {
    super(1, 0, (a, b) -> (a & 1) == 0 || a < b, d -> d != 9);
  }
}
