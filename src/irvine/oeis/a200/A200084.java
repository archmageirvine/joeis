package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200084 Number of 0..n arrays x(0..5) of 6 elements with zero 4th differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200084 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200084() {
    super(6, 4);
  }
}
