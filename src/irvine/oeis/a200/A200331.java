package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200331 Number of 0..n arrays x(0..7) of 8 elements with zero 4th differences.
 * @author Gregory Morse
 */
public class A200331 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200331() {
    super(8, 4);
  }
}
