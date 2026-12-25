package irvine.oeis.a267;

import irvine.oeis.triangle.GaussianTraceTriangle;

/**
 * A267484 Triangle of coefficients of Gaussian polynomials [2n+5,4]_q represented as finite sum of terms (1+q^2)^k*q^(g-k), where k = 0,1,...,g with g=4n+2.
 * @author Gregory Morse
 */
public class A267484 extends GaussianTraceTriangle {

  /** Construct the sequence. */
  public A267484() {
    super(5, 4);
  }
}
