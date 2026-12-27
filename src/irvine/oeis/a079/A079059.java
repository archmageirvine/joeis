package irvine.oeis.a079;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A079059 Decimal expansion of product( p == 3 (mod 4), sqrt(1-p^-2)).
 * @author Gregory Morse
 */
public class A079059 extends DecimalExpansionSequence {

  // Euler transform of eta(s) or beta(s), with step 1 or 2 respectively.
  // After m differences the tail is at most 2^-m, by complete monotonicity.
  private static Z sum(final int step, final int s, final int m) {
    Z binomial = Z.ONE;
    Z weight = Z.ONE.shiftLeft(m).subtract(1);
    Z res = weight;
    for (int k = 1; k < m; ++k) {
      binomial = binomial.multiply(m + 1 - k).divide(k);
      weight = weight.subtract(binomial);
      final Z denom = Z.valueOf((long) step * k + 1).pow(s);
      if (weight.compareTo(denom) < 0) {
        break;
      }
      res = res.signedAdd((k & 1) == 0, weight.divide(denom));
    }
    return res;
  }

  /** Construct the sequence. */
  public A079059() {
    super(0, new CR() {
      @Override
      protected Z approximate(final int precision) {
        // For P(s) = product over p = 3 mod 4 of (1-p^-s),
        // P(s)^2 = P(2s) beta(s) / ((1-2^-s) zeta(s)).
        // The extra bits absorb at most m discarded fractions at each
        // level. The omitted P(2s) at the top differs from 1 by O(2^-m).
        final int m = Math.max(16, 40 - precision);
        CR p = CR.ONE;
        for (int s = Integer.highestOneBit(m); s >= 2; s /= 2) {
          final Z q = Z.ONE.shiftLeft(s);
          final Q ratio = new Q(sum(2, s, m).multiply(q.subtract(2)), sum(1, s, m).multiply(q.subtract(1)));
          p = p.multiply(ratio).sqrt();
        }
        return scale(p.sqrt().getApprox(precision - 3), -3);
      }
    });
  }
}
