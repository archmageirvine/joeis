package irvine.math.cr.functions;

import java.util.ArrayList;
import java.util.List;

import irvine.math.cr.CR;
import irvine.math.z.Z;

/**
 * Riemann zeta on the positive real axis away from its pole, via Euler's transform of eta.
 * @author Gregory Morse
 */
public final class EtaZeta extends CrFunction1 {
  @Override
  public CR cr(final CR s) {
    final CR exponent = s.negate();
    final CR eta = new CR() {
      private final List<CR> mTerms = new ArrayList<>();

      @Override
      protected Z approximate(final int precision) {
        final int count = Math.max(12, Math.addExact(Math.negateExact(precision), 8));
        final int guard = 8 + Integer.SIZE - Integer.numberOfLeadingZeros(count);
        final int work = Math.subtractExact(precision, guard);
        while (mTerms.size() < count) {
          mTerms.add(CR.valueOf(mTerms.size() + 1L).pow(exponent));
        }
        // The Euler transform sums differences of (k+1)^(-s) with weights 2^(-j-1).
        // Each difference is the integral of a weight in [0,1] against a probability
        // measure, so truncating after count differences leaves at most 2^(-count).
        // Collect coefficients of (k+1)^(-s): the tail sums of row count of Pascal's triangle.
        Z weight = Z.ONE.shiftLeft(count).subtract(1);
        Z choose = Z.ONE;
        Z sum = Z.ZERO;
        for (int k = 0; k < count; ++k) {
          sum = sum.signedAdd((k & 1) == 0, mTerms.get(k).getApprox(work).multiply(weight));
          choose = choose.multiply(count - k).divide(k + 1);
          weight = weight.subtract(choose);
        }
        final int shift = Math.addExact(count, guard);
        return sum.add(Z.ONE.shiftLeft(shift - 1)).shiftRight(shift);
      }
    };
    return eta.divide(CR.ONE.subtract(CR.TWO.pow(CR.ONE.subtract(s))));
  }
}
