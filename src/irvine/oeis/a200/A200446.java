package irvine.oeis.a200;

import irvine.oeis.PolynomialWordSequence;

/**
 * A200446 Number of 0..n arrays x(0..9) of 10 elements with zero 5th differences.
 * @author Gregory Morse
 */
public class A200446 extends PolynomialWordSequence {

  /** Construct the sequence. */
  public A200446() {
    super(10, 5);
  }
}
