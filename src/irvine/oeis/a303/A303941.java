package irvine.oeis.a303;

import irvine.oeis.triangle.WeightedStepTriangle;

/**
 * A303941 Triangle read by rows: T(0,0) = 1; T(n,k) = 3*T(n-1,k) - 2*T(n-2,k-1) for k = 0..floor(n/2); T(n,k)=0 for n or k &lt; 0. Triangle of coefficients of Fermat polynomials.
 * @author Gregory Morse
 */
public class A303941 extends WeightedStepTriangle {

  /** Construct the sequence. */
  public A303941() {
    super(3, -2, 2, 1);
  }
}
