package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200157 Number of 0..n arrays x(0..5) of 6 elements with zero 5th difference.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200157 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200157() {
    super(6, 5);
  }
}
