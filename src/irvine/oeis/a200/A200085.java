package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200085 Number of 0..n arrays x(0..6) of 7 elements with zero 5th differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200085 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200085() {
    super(7, 5);
  }
}
