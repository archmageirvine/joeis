package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200276 Number of 0..n arrays x(0..8) of 9 elements with zero 6th differences.
 * @author Gregory Morse
 */
public class A200276 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200276() {
    super(9, 6);
  }
}
