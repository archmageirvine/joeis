package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200274 Number of 0..n arrays x(0..6) of 7 elements with zero 4th differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200274 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200274() {
    super(7, 4);
  }
}
