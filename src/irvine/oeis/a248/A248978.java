package irvine.oeis.a248;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A248978 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation of 1 + x + x^2 + ... + x^n to the polynomial A_k*(x-3k)^k for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A248978 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A248978() {
    super(k -> -3L * k, k -> 1);
  }
}
