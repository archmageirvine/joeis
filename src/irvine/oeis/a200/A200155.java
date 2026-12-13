package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200155 Number of 0..n arrays x(0..3) of 4 elements with zero 3rd differences.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200155 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200155() {
    super(4, 3);
  }
}
