package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200332 Number of 0..n arrays x(0..8) of 9 elements with zero 5th differences.
 * @author Gregory Morse
 */
public class A200332 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200332() {
    super(9, 5);
  }
}
