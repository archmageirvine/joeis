package irvine.oeis.a249;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A249269 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation Sum_{k=0..n} x^k = Sum_{k=0..n} A_k*(x-3*(-1)^k)^k.
 * @author Gregory Morse
 */
public class A249269 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A249269() {
    super(k -> (k & 1) == 0 ? -3 : 3, k -> 1);
  }
}
