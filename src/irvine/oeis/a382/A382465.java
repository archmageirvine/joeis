package irvine.oeis.a382;

import irvine.oeis.base.DigitPairWalk;

/**
 * A382465 Positive integers such that every even digit except the first is immediately preceded by a smaller digit.
 * @author Gregory Morse
 */
public class A382465 extends DigitPairWalk {

  /** Construct the sequence. */
  public A382465() {
    super(1, false, (a, b) -> (b & 1) != 0 || a < b);
  }
}
