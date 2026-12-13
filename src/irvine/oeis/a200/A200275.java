package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200275 Number of 0..n arrays x(0..7) of 8 elements with zero 5th differences.
 * @author Gregory Morse
 */
public class A200275 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200275() {
    super(8, 5);
  }
}
