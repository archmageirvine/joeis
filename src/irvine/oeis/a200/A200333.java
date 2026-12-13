package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200333 Number of 0..n arrays x(0..9) of 10 elements with zero 6th differences.
 * @author Gregory Morse
 */
public class A200333 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200333() {
    super(10, 6);
  }
}
