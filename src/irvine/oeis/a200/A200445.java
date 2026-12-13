package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200445 Number of 0..n arrays x(0..8) of 9 elements with zero 4th differences.
 * @author Gregory Morse
 */
public class A200445 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200445() {
    super(9, 4);
  }
}
