package irvine.oeis.a247;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A247236 Triangle read by rows: T(n,k) appears in the transformation Sum_{k=0..n} (k+1)*x^k = Sum_{k=0..n} T(n,k)*(x+k)^k.
 * @author Gregory Morse
 */
public class A247236 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A247236() {
    super(k -> k, k -> k + 1L);
  }
}
