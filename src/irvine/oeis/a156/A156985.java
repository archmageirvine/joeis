package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A156985 Triangle formed by coefficients of the expansion of p(x,n) = (1-x)^(2*n + 1)*Sum_{j &gt;= 0} (1 +j +j^2)^n * x^j.
 * @author Gregory Morse
 */
public class A156985 extends PolynomialNumeratorRows {

  /** Construct the sequence. */
  public A156985() {
    super(0, 0, n -> numerator(2 * n, j -> Z.valueOf(1L + j + (long) j * j).pow(n)));
  }
}
