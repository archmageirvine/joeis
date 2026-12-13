package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200371 Number of 0..n arrays x(0..8) of 9 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200371 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200371() {
    super(9, 3);
  }
}
