package irvine.oeis.a382;

import irvine.oeis.base.DigitPairWalk;

/**
 * A382624 Positive integers such that every even digit except the leftmost is immediately preceded by a larger digit.
 * @author Gregory Morse
 */
public class A382624 extends DigitPairWalk {

  /** Construct the sequence. */
  public A382624() {
    super(1, false, (a, b) -> (b & 1) != 0 || a > b);
  }
}
