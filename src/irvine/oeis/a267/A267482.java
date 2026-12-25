package irvine.oeis.a267;

import irvine.oeis.triangle.GaussianTraceTriangle;

/**
 * A267482 Triangle of coefficients of Gaussian polynomials [2n+1,1]_q represented as finite sum of terms (1+q^2)^k*q^(g-k), where k = 0,1,...,g with g=n.
 * @author Gregory Morse
 */
public class A267482 extends GaussianTraceTriangle {

  /** Construct the sequence. */
  public A267482() {
    super(1, 1);
  }
}
