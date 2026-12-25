package irvine.oeis.a123;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A123217 Triangle read by rows: the n-th row consists of the coefficients in the expansion of Sum_{j=0..n} A123162(n,j)*x^j*(1 - x)^(n - j).
 * @author Gregory Morse
 */
public class A123217 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A123217() {
    super(0, 0, n -> bernstein(n, j -> j == 0 ? Z.ONE : Binomial.binomial(2L * n - 1, 2L * j - 1)));
  }
}
