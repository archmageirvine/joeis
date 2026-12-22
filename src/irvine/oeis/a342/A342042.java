package irvine.oeis.a342;

import irvine.oeis.base.DigitPairWalk;

/**
 * A342042 When a digit d in the digit-stream of this sequence is even, the next digit is &gt; d.
 * @author Gregory Morse
 */
public class A342042 extends DigitPairWalk {

  /** Construct the sequence. */
  public A342042() {
    super(1, 0, (a, b) -> (a & 1) != 0 || a < b, d -> true);
  }
}
