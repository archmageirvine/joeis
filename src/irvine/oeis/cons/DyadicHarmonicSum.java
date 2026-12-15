package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.q.HarmonicSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Decimal expansion of a sum of products of generalized harmonic numbers
 * divided by 2^k and a power of k or k+1.
 * @author Gregory Morse
 */
public class DyadicHarmonicSum extends DecimalExpansionSequence {

  private static CR sum(final int power, final int shift, final int[] orders) {
    return new CR() {
      @Override
      protected Z approximate(final int precision) {
        if (precision >= 2) {
          return Z.ZERO;
        }
        final HarmonicSequence[] h = new HarmonicSequence[orders.length];
        for (int j = 0; j < h.length; ++j) {
          h[j] = new HarmonicSequence(orders[j]);
        }
        // H(k,r) <= k, so the summand is bounded by k/2^k.
        // The tail beyond n is at most (n+2)/2^n.
        final int bits = Math.max(8, -precision);
        final int guard = Integer.SIZE - Integer.numberOfLeadingZeros(bits) + 5;
        Z total = Z.ZERO;
        for (int k = 1; k <= bits + guard; ++k) {
          Q product = Q.ONE;
          for (final HarmonicSequence seq : h) {
            product = product.multiply(seq.nextQ());
          }
          total = total.add(product.num().shiftLeft(bits + guard - k)
            .divide(product.den().multiply(Z.valueOf(k + shift).pow(power))));
        }
        final int drop = bits + guard + precision;
        return total.add(Z.ONE.shiftLeft(drop - 1)).shiftRight(drop);
      }
    };
  }

  /**
   * Construct the sequence.
   * @param offset decimal offset
   * @param power exponent of the polynomial denominator
   * @param shift shift of the index in the denominator
   * @param orders harmonic orders, all positive, at most power+1 factors
   */
  protected DyadicHarmonicSum(final int offset, final int power, final int shift, final int... orders) {
    super(offset, sum(power, shift, orders.clone()));
  }
}
