package irvine.oeis.a319;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A319092 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1, k) + 2*T(n-1, k-1) + 3*T(n-1, k-2) + 4*T(n-1, k-3) + 5*T(n-1, k-4) + 6*T(n-1, k-5) for k = 0..5*n; T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A319092 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A319092() {
    super(0, 0, n -> power(Polynomial.create(1, 2, 3, 4, 5, 6), n));
  }
}
