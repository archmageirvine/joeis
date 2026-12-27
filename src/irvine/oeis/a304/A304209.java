package irvine.oeis.a304;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A304209 Triangle read by rows: T(0,0)=1; T(n,k) = 2*T(n-1,k)-2*T(n-1,k-1)+T(n-1,k-2), for k = 0, 1, ..., 2*n; T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A304209 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A304209() {
    super(0, 0, n -> power(Polynomial.create(2, -2, 1), n));
  }
}
