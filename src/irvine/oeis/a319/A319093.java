package irvine.oeis.a319;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A319093 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1, k) + T(n-1, k-1) - T(n-1, k-2) + 2*T(n-1, k-3) + T(n-1, k-4) for k = 0..4*n; T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A319093 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A319093() {
    super(0, 0, n -> power(Polynomial.create(1, 1, -1, 2, 1), n));
  }
}
