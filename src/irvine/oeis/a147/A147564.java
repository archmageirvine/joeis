package irvine.oeis.a147;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialNumeratorRows;

/**
 * A147564 Triangle, T(n, k) = coefficients [x^k]( p(x, n) ), where p(x, n) = (1+x)^n +2*x*[n=2] for n &lt; 3, otherwise (1+x)^n + 2*(n*x+1)*(1+x)^(n-2) -2, read by rows.
 * @author Gregory Morse
 */
public class A147564 extends PolynomialNumeratorRows {

  private static Z[] polynomial(final int n) {
    final Z[] row = binomial(n);
    if (n == 2) {
      row[1] = Z.FOUR;
    } else if (n > 2) {
      for (int k = 1; k < n; ++k) {
        row[k] = row[k].add(Binomial.binomial(n - 2, k)
          .add(Binomial.binomial(n - 2, k - 1).multiply(n)).multiply2());
      }
    }
    return row;
  }

  /** Construct the sequence. */
  public A147564() {
    super(0, 0, A147564::polynomial);
  }
}
