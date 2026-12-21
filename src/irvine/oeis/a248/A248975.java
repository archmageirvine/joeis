package irvine.oeis.a248;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A248975 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation of 1 + x + x^2 + ... + x^n to the polynomial A_k*(x+(-1)^k)^k for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A248975 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A248975() {
    super(k -> (k & 1) == 0 ? 1 : -1, k -> 1);
  }
}
