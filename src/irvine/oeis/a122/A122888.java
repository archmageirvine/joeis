package irvine.oeis.a122;

import irvine.oeis.PolynomialIterationSequence;

/**
 * A122888 Triangle, read by rows, where row n lists the coefficients of x^k, k=1..2^n, in the n-th iteration of (x + x^2) for n&gt;=0.
 * + x^2) for n&gt;=0.
 * @author Gregory Morse
 */
public class A122888 extends PolynomialIterationSequence {

  /** Construct the sequence. */
  public A122888() {
    super(0, 1, 1);
  }
}
