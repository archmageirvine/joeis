package irvine.oeis.a253;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A253383 Triangle read by rows: T(n,k) is the coefficient A_k in the transformation Sum_{k=0..n} (k+1)*x^k = Sum_{k=0..n} A_k*(x-3k)^k.
 * @author Gregory Morse
 */
public class A253383 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A253383() {
    super(k -> -3L * k, k -> k + 1L);
  }
}
