package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200374 Number of 0..n arrays x(0..11) of 12 elements with zero 6th differences.
 * @author Gregory Morse
 */
public class A200374 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200374() {
    super(12, 6);
  }
}
