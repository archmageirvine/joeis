package irvine.oeis.a086;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A086744 Decimal expansion of Product_{n&gt;=1} (2n/(2n+1))^((-1)^t(n)), where t(n) = A010060(n) is the Thue-Morse sequence.
 * @author Gregory Morse
 */
public class A086744 extends DecimalExpansionSequence {

  // With e(j) = (-1)^t(j), the logarithm is Sum_{m>=2} e(m) log m.
  // For m = 2^k+j expand log m about 2^(k+1). The constant cancels.
  // Let h(r) sum the moments Sum_{j<2^k} e(j)(1-j/2^k)^r over k>=0.
  // Splitting the block into halves gives h(r) = 1 + 2^(-r) Sum_{s<r} C(r,s)h(s).
  // Only k<=r contribute. Subtract the k=0 term to start with m=2.
  private static final CR LOG = new CR() {
    @Override
    protected Z approximate(final int precision) {
      // By induction 1 <= h(r) <= r+1. The tail after n terms is <= 2^(-n).
      final int n = Math.max(1, 4 - precision);
      final int bits = n + 34 - Integer.numberOfLeadingZeros(n);
      final Z[] h = new Z[n + 1];
      h[0] = Z.ONE.shiftLeft(bits);
      Z sum = Z.ZERO;
      for (int r = 1; r <= n; ++r) {
        Z t = Z.ZERO;
        Z binom = Z.ONE;
        for (int s = 0; s < r; ++s) {
          t = t.add(h[s].multiply(binom));
          binom = binom.multiply(r - s).divide(s + 1);
        }
        // Truncation costs less than r units in h(r), hence less than
        // two units per summand of Sum_{r>=1} (h(r)-1)/(r*2^r).
        final Z v = t.shiftRight(r);
        h[r] = h[0].add(v);
        sum = sum.add(v.shiftRight(r).divide(r));
      }
      return scale(sum, -bits - precision);
    }
  };

  /** Construct the sequence. */
  public A086744() {
    super(1, LOG.exp());
  }
}
