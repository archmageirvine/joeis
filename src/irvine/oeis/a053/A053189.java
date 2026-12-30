package irvine.oeis.a053;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A053189 Hamming weights (or nonlinearity) of degree 5 rotation-symmetric functions.
 * @author Gregory Morse
 */
public class A053189 extends LinearRecurrence {

  /** Construct the sequence. */
  public A053189() {
    // Signed cyclic run counts have denominator 1 - 2*(x^2 + ... + x^5).
    // Hamming weight also contributes 1 - 2*x. At n = 5 there is only one monomial.
    super(5, new long[] {-4, -2, -2, -2, 2, 2}, new long[] {6, 8, 24, 46, 110, 232}, 1);
  }
}
