package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200447 Number of 0..n arrays x(0..10) of 11 elements with zero 6th differences.
 * @author Gregory Morse
 */
public class A200447 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200447() {
    super(11, 6);
  }
}
