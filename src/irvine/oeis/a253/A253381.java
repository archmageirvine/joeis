package irvine.oeis.a253;

import irvine.oeis.triangle.ShiftedPowerBasisTriangle;

/**
 * A253381 Triangle read by rows: T(n,k) appears in the transformation Sum_{k=0..n} (k+1)*x^k = Sum_{k=0..n} T(n,k)*(x+2k)^k.
 * @author Gregory Morse
 */
public class A253381 extends ShiftedPowerBasisTriangle {

  /** Construct the sequence. */
  public A253381() {
    super(k -> 2L * k, k -> k + 1L);
  }
}
