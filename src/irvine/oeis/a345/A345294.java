package irvine.oeis.a345;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A345294 Decimal expansion of Product_{p primes} (1 - 1/p)*(1 + (1 + 1/p)*Sum_{k&gt;=1} 1/(p^k + p^(-k-1))).
 * @author Gregory Morse
 */
public class A345294 extends DecimalExpansionSequence {

  // Coefficient of x^n in Sum_{j>=1} x^j / (1 + x^(2j+1)).
  static int coeff(final int n) {
    int sum = 0;
    for (int j = 1; j <= n; ++j) {
      final int d = 2 * j + 1;
      if ((n - j) % d == 0) {
        sum += ((n - j) / d & 1) == 0 ? 1 : -1;
      }
    }
    return sum;
  }

  /** Construct the sequence. */
  public A345294() {
    super(1, SeriesEulerProduct.product(k -> new Q(coeff(k) - coeff(k - 2))));
  }
}
