package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200444 Number of 0..n arrays x(0..7) of 8 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200444 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200444() {
    super(8, 3);
  }
}
