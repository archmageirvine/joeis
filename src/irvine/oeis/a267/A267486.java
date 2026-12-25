package irvine.oeis.a267;

import irvine.oeis.triangle.GaussianTraceTriangle;

/**
 * A267486 Triangle of coefficients of Gaussian polynomials [2n+7,6]_q represented as finite sum of terms (1+q^2)^k*q^(g-k), where k = 0,1,...,g with g=6n+3.
 * @author Gregory Morse
 */
public class A267486 extends GaussianTraceTriangle {

  /** Construct the sequence. */
  public A267486() {
    super(7, 6);
  }
}
