package irvine.oeis.a267;

import irvine.oeis.triangle.GaussianTraceTriangle;

/**
 * A267485 Triangle of coefficients of Gaussian polynomials [2n+5,5]_q represented as finite sum of terms (1+q^2)^k*q^(g-k), where k = 0,1,...,g with g=5n.
 * @author Gregory Morse
 */
public class A267485 extends GaussianTraceTriangle {

  /** Construct the sequence. */
  public A267485() {
    super(5, 5);
  }
}
