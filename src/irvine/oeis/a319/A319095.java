package irvine.oeis.a319;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A319095 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1, k) + T(n-1, k-1) + T(n-1, k-2) + 3*T(n-1, k-3) + T(n-1, k-4) + T(n-1, k-5) + T(n-1, k-6) + T(n-1, k-7) for k = 0..7*n; T(n,k) = 0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A319095 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A319095() {
    super(0, 0, n -> power(Polynomial.create(1, 1, 1, 3, 1, 1, 1, 1), n));
  }
}
