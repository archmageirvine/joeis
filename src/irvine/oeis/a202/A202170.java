package irvine.oeis.a202;

import irvine.oeis.base.SquareDigitsSequence;

/**
 * A202170 Numbers k such that k^2 has only digits 0, 4 and 8.
 * @author Gregory Morse
 */
public class A202170 extends SquareDigitsSequence {

  /** Construct the sequence. */
  public A202170() {
    super(1, 10, 4, "0, 4, 8");
  }
}
