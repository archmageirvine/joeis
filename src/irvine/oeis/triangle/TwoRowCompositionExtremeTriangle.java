package irvine.oeis.triangle;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * Distribution of a minimum or maximum entry of a two-row matrix composition.
 * @author Gregory Morse
 */
public class TwoRowCompositionExtremeTriangle extends LambdaTable {

  private static class Bounds {
    private final Map<Integer, GeneratingFunctionSequence> mSeries = new HashMap<>();
    private final boolean mMaximum;

    Bounds(final boolean maximum) {
      mMaximum = maximum;
    }

    private GeneratingFunctionSequence bounded(final int k) {
      final long[] den;
      if (mMaximum) {
        // 1/(1-W), W = (1-x^(k+1))^2/(1-x)^2 - 1.
        den = new long[2 * k + 3];
        den[0] = 1;
        den[1] = -4;
        den[2] = 2;
        den[k + 1] += 2;
        --den[2 * k + 2];
      } else {
        // Minimum at least k; a positive k already excludes the zero column.
        den = new long[Math.max(3, 2 * k + 1)];
        den[0] = 1;
        den[1] = k == 0 ? -4 : -2;
        den[2] = k == 0 ? 2 : 1;
        if (k > 0) {
          --den[2 * k];
        }
      }
      return new GeneratingFunctionSequence(new long[] {1, -2, 1}, den);
    }

    private Z bound(final int n, final int k) {
      if (mMaximum ? k == 0 : k > n / 2) {
        return Z.ZERO;
      }
      return mSeries.computeIfAbsent(k, this::bounded).a(n);
    }

    private Z exact(final int n, final int k) {
      return bound(n, k).subtract(bound(n, k + (mMaximum ? -1 : 1)));
    }
  }

  /**
   * Construct the triangle for positive total weight.
   * @param maximum count by maximum rather than minimum
   */
  protected TwoRowCompositionExtremeTriangle(final boolean maximum) {
    super(1, 1, n -> maximum ? new Integer[] {1, n} : new Integer[] {0, n / 2}, new Bounds(maximum)::exact);
  }
}
