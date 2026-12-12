package irvine.math.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.IntFunction;

import irvine.math.z.Z;

/**
 * Necklaces with zero label sum and first differences between -k and k.
 * @author Gregory Morse
 */
public final class BoundedDifferenceNecklaces {

  private final int mK;
  private final int mWidth;
  private final boolean mReversal;
  private final List<Z> mCycles = new ArrayList<>();
  private final Z[][][] mByStart;

  /**
   * Prepare counts with fixed label radius.
   * @param k greatest absolute label
   * @param reversal whether reflections are included
   */
  public BoundedDifferenceNecklaces(final int k, final boolean reversal) {
    mK = k;
    mWidth = 2 * k + 1;
    mReversal = reversal;
    mByStart = new Z[k + 1][mWidth][mWidth];
    for (int a = 0; a <= k; ++a) {
      mByStart[a][k + a][k + a] = Z.ONE;
    }
    mCycles.add(Z.ZERO);
    mCycles.add(Z.ONE);
  }

  private Z[][] step(final Z[][] prev, final int weight) {
    final int sums = prev[0].length;
    final Z[][] next = new Z[mWidth][sums + 2 * mK * weight];
    for (int s = 0; s < sums; ++s) {
      Z total = Z.ZERO;
      for (int b = 0; b < mK; ++b) {
        if (prev[b][s] != null) {
          total = total.add(prev[b][s]);
        }
      }
      for (int b = 0; b < mWidth; ++b) {
        if (b + mK < mWidth && prev[b + mK][s] != null) {
          total = total.add(prev[b + mK][s]);
        }
        if (!total.isZero()) {
          next[b][s + b * weight] = total;
        }
        if (b >= mK && prev[b - mK][s] != null) {
          total = total.subtract(prev[b - mK][s]);
        }
      }
    }
    return next;
  }

  private void extend() {
    final int n = mCycles.size();
    Z total = Z.ZERO;
    for (int a = 0; a <= mK; ++a) {
      final Z[][] next = step(mByStart[a], 1);
      mByStart[a] = next;
      for (int b = a; b < mWidth; ++b) {
        final Z value = next[b][n * mK];
        if (value != null) {
          // Other starting labels give the same count by simultaneous sign reversal.
          total = total.add(a == 0 ? value : value.multiply2());
        }
      }
    }
    mCycles.add(total);
  }

  private Z reflected(final int n, final boolean edge) {
    final boolean odd = (n & 1) != 0;
    final int length = n / 2 + (edge ? 0 : 1);
    final int firstWeight = edge ? 2 : 1;
    Z[][] prev = new Z[mWidth][2 * mK * firstWeight + 1];
    for (int a = 0; a < mWidth; ++a) {
      prev[a][a * firstWeight] = Z.ONE;
    }
    for (int j = 1; j < length; ++j) {
      prev = step(prev, !odd && !edge && j == length - 1 ? 1 : 2);
    }
    Z total = Z.ZERO;
    for (final Z[] row : prev) {
      final Z value = row[mK * n];
      if (value != null) {
        total = total.add(value);
      }
    }
    return total;
  }

  /**
   * Count orbits of length n with zero sum and bounded adjacent differences.
   * @param n number of beads
   * @return orbit count
   */
  public Z count(final long n) {
    final int length = Math.toIntExact(n);
    while (mCycles.size() <= length) {
      extend();
    }
    final IntFunction<Z> cycles = mCycles::get;
    if (!mReversal) {
      return NecklaceOrbits.necklaces(length, cycles);
    }
    final Z edge = (length & 1) == 0 ? reflected(length, true) : Z.ZERO;
    return NecklaceOrbits.bracelets(length, cycles, reflected(length, false), edge);
  }

  /**
   * Supply an array indexed by length and radius.
   * @param reversal whether reflections are included
   * @return array term function
   */
  public static BiFunction<Integer, Integer, Z> array(final boolean reversal) {
    final Map<Integer, BoundedDifferenceNecklaces> byRadius = new HashMap<>();
    return (n, k) -> byRadius.computeIfAbsent(k, r -> new BoundedDifferenceNecklaces(r, reversal)).count(n);
  }
}
