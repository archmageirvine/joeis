package irvine.oeis.a393;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393950 Decimal expansion of (1/zeta(2))^2 * Product_{p prime} ((p/(p+2)) * Product_{k&gt;=0} (1 + 2/p^(2^k))).
 * @author Gregory Morse
 */
public class A393950 extends DecimalExpansionSequence {

  // The coefficients of Product (1 + 2*x^(2^k)) follow from binary expansion.
  private static long coeff(final int n) {
    return n < 0 ? 0 : 1L << Integer.bitCount(n);
  }

  /** Construct the sequence. */
  public A393950() {
    super(0, SeriesEulerProduct.product(k -> {
      final int n = k / 2;
      return (k & 1) == 1 ? Q.ZERO : new Q(coeff(n) - 2 * coeff(n - 1) + coeff(n - 2));
    }));
  }
}
