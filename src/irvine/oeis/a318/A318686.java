package irvine.oeis.a318;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A318686 Triangle read by rows: T(0,0) = 1; T(n,k) = T(n-1,k) - 2*T(n-1,k-2) + T(n-1,k-3) for k = 0..3n; T(n,k)=0 for n or k &lt; 0.
 * @author Gregory Morse
 */
public class A318686 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A318686() {
    super(0, 0, n -> power(Polynomial.create(1, 0, -2, 1), n));
  }
}
