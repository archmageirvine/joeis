package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200373 Number of 0..n arrays x(0..10) of 11 elements with zero 5th differences.
 * @author Gregory Morse
 */
public class A200373 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200373() {
    super(11, 5);
  }
}
