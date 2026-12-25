package irvine.oeis.a299;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A299989 Triangle read by rows: T(n,0) = 0 for n &gt;= 0; T(n,2*k+1) = A152842(2*n,2*(n-k)) and T(n,2*k) = A152842(2*n,2*(n-k)+1) for n &gt;= k &gt; 0.
 * @author Gregory Morse
 */
public class A299989 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A299989() {
    super(0, 0, n -> power(Polynomial.create(3, 4, 1), n).shift(1));
  }
}
