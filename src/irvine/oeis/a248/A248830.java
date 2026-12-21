package irvine.oeis.a248;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A248830 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation of 1 + x + x^2 + ... + x^n to the polynomial A_k*(x-2k)^k for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A248830 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A248830() {
    super(k -> -2L * k, k -> 1);
  }
}
