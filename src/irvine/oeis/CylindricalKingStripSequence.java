package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.recur.LinearRecurrence;

/**
 * Maximum placements of nonattacking kings on cylinders of fixed even width.
 * @author Gregory Morse
 */
public class CylindricalKingStripSequence extends Sequence1 {
  private final List<LinearRecurrence> mParts = new ArrayList<>();
  private final List<Integer> mMultiplicity = new ArrayList<>();

  /**
   * Constructs the sequence for a 2h by 2n board with the 2n direction cyclic.
   * @param h half the fixed width, from 1 to 12
   */
  public CylindricalKingStripSequence(final int h) {
    if (h < 1 || h > 12) {
      throw new IllegalArgumentException("Expected half-width between 1 and 12");
    }
    final Map<String, Integer> ids = new HashMap<>();
    for (int heights = 0; heights < (1 << h); ++heights) {
      final long[] trace = traces(h, heights);
      // Newton's identities give the characteristic polynomial from these
      // traces. Equal initial traces therefore imply equal traces at all orders.
      final int id = ids.computeIfAbsent(Arrays.toString(trace), unused -> {
        mParts.add(recurrence(trace));
        mMultiplicity.add(0);
        return mParts.size() - 1;
      });
      mMultiplicity.set(id, mMultiplicity.get(id) + 1);
    }
  }

  private static int interval(final int from, final int until) {
    return (1 << until) - (1 << from);
  }

  private static long[] traces(final int h, final int heights) {
    final int dim = h + 1;
    final int down = heights & ~(heights >>> 1);
    final int up = ~heights & (heights >>> 1);
    final int[] edges = new int[dim];
    for (int a = 0; a < dim; ++a) {
      for (int b = 0; b < dim; ++b) {
        // Each 2x2 block has one king. Its vertical choice must be constant
        // along a cyclic block column, and its horizontal choice in one
        // block row is a cut. Only corner-adjacent blocks can conflict
        // after these constraints have been imposed.
        if (b >= a + 2 ? (down & interval(a, b - 1)) == 0
          : a < b + 2 || (up & interval(b, a - 1)) == 0) {
          edges[a] |= 1 << b;
        }
      }
    }
    final long[] trace = new long[dim];
    long[][] cur = new long[dim][dim];
    long[][] next = new long[dim][dim];
    for (int i = 0; i < dim; ++i) {
      cur[i][i] = 1;
    }
    for (int n = 0; n < dim; ++n) {
      for (int i = 0; i < dim; ++i) {
        Arrays.fill(next[i], 0);
        for (int j = 0; j < dim; ++j) {
          final long v = cur[i][j];
          for (int e = edges[j]; e != 0; e &= e - 1) {
            next[i][Integer.numberOfTrailingZeros(e)] += v;
          }
        }
        trace[n] += next[i][i];
      }
      final long[][] tmp = cur;
      cur = next;
      next = tmp;
    }
    // At initialization all traces are at most 13^13.
    return trace;
  }

  private static LinearRecurrence recurrence(final long[] trace) {
    final Z[] c = new Z[trace.length + 1];
    c[0] = Z.ONE;
    int degree = 0;
    for (int j = 1; j < c.length; ++j) {
      Z s = Z.ZERO;
      for (int k = 1; k <= j; ++k) {
        s = s.add(c[j - k].multiply(trace[k - 1]));
      }
      c[j] = s.negate().divide(j);
      if (!c[j].isZero()) {
        degree = j;
      }
    }
    // Zero eigenvalues contribute nothing at the positive indices.
    final long[] coefficients = new long[degree];
    for (int k = 0; k < degree; ++k) {
      coefficients[k] = c[degree - k].negate().longValueExact();
    }
    return new LinearRecurrence(1, coefficients, Arrays.copyOf(trace, degree));
  }

  @Override
  public Z next() {
    Z result = Z.ZERO;
    for (int k = 0; k < mParts.size(); ++k) {
      result = result.add(mParts.get(k).next().multiply(mMultiplicity.get(k)));
    }
    return result;
  }
}
