package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200372 Number of 0..n arrays x(0..9) of 10 elements with zero 4th differences.
 * @author Gregory Morse
 */
public class A200372 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200372() {
    super(10, 4);
  }
}
