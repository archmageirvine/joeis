package irvine.oeis.a247;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A247237 Triangle read by rows: T(n,k) is the coefficient in the transformation Sum_{k=0..n} (k+1)*x^k = Sum_{k=0..n} T(n,k)*(x-k)^k.
 * @author Gregory Morse
 */
public class A247237 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A247237() {
    super(k -> -k, k -> k + 1L);
  }
}
