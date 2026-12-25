package irvine.oeis.a267;

import irvine.oeis.triangle.GaussianTraceTriangle;

/**
 * A267483 Triangle of coefficients of Gaussian polynomials [2n+3,2]_q represented as finite sum of terms (1+q^2)^k*q^(g-k), where k = 0,1,...,g with g=2n+1.
 * @author Gregory Morse
 */
public class A267483 extends GaussianTraceTriangle {

  /** Construct the sequence. */
  public A267483() {
    super(3, 2);
  }
}
