package irvine.oeis.a242;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A242598 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation of 1 + x + x^2 + ... + x^n to the polynomial A_k*(x-k)^k for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A242598 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A242598() {
    super(k -> -k, k -> 1);
  }
}
