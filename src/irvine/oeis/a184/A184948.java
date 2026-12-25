package irvine.oeis.a184;

import irvine.math.polynomial.Polynomial;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A184948 Triangle read by rows: SM(n,m) is the number of symmetric 0-1 matrices of order n such that the total number of 1's is m (n &gt;= 1, 0 &lt;= m &lt;= n^2).
 * @author Gregory Morse
 */
public class A184948 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A184948() {
    super(1, 1, n -> RING.multiply(power(Polynomial.create(1, 1), n), power(Polynomial.create(1, 0, 1), Math.toIntExact(n * (n - 1L) / 2))));
  }
}
