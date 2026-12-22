package irvine.oeis.a382;

import irvine.oeis.base.DigitPairWalk;

/**
 * A382938 Nonnegative integers such that every odd digit except the leftmost is immediately preceded by a larger digit.
 * @author Gregory Morse
 */
public class A382938 extends DigitPairWalk {

  /** Construct the sequence. */
  public A382938() {
    super(1, true, (a, b) -> (b & 1) == 0 || a > b);
  }
}
