package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunctionInt3;
import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts labeled set partitions with prescribed numbers of blocks or distinct block sizes.
 * @author Gregory Morse
 */
public final class LabeledBlockProfiles {
  /** Treatment of blocks of a common size. */
  public enum Mode {
    /** Every block size has multiplicity at most one. */
    DISTINCT,
    /** Mark a size once when its multiplicity is positive. */
    VARIETY,
    /** Order the blocks, breaking equal-size ties by least element. */
    ORDERED
  }

  private final Mode mMode;
  private final LabeledBlockCounts mBlocks = new LabeledBlockCounts();
  private final List<Z[]> mRows = new ArrayList<>(List.<Z[]>of(new Z[] {Z.ONE}));
  private final List<List<Z>> mLog = new ArrayList<>(List.of(List.of(Z.ZERO)));
  private final MemoryFunctionInt3<Z> mCounts = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int s) {
      Z result = count(n, k, s - 1);
      Z choose = Z.ONE;
      final int limit = Math.min(n / s, k);
      for (int j = 1; j <= limit; ++j) {
        final int r = n - s * j;
        choose = choose.multiply(mBlocks.binomial(r + s)[s]).divide(j);
        final Z weight = choose.multiply(mBlocks.binomial(k)[j]);
        result = result.add(weight.multiply(count(r, k - j, s - 1)));
      }
      return result;
    }
  };

  /**
   * Construct the profile counter.
   * @param mode interpretation of the marked statistic
   */
  public LabeledBlockProfiles(final Mode mode) {
    mMode = mode;
  }

  private Z logCoefficient(final int n, final int k) {
    final Z f = Functions.FACTORIAL.z(n);
    final Z value;
    if (mMode == Mode.DISTINCT) {
      if (n % k != 0) {
        return Z.ZERO;
      }
      final int s = n / k;
      value = f.divide(Functions.FACTORIAL.z(s).pow(k)).multiply(s);
    } else {
      Z total = Z.ZERO;
      for (int s = 1; s <= n / k; ++s) {
        if (n % s == 0) {
          final int r = n / s;
          final Z groups = f.divide(Functions.FACTORIAL.z(r).multiply(Functions.FACTORIAL.z(s).pow(r)));
          total = total.add(groups.multiply(Functions.STIRLING2.z(r, k)));
        }
      }
      value = total.multiply(Functions.FACTORIAL.z(k - 1)).multiply(n);
    }
    return (k & 1) == 1 ? value : value.negate();
  }

  private void appendRow() {
    final int n = mRows.size();
    final int max = (Functions.SQRT.i(8L * n + 1) - 1) / 2;
    final Z[] row = new Z[max + 1];
    Arrays.fill(row, Z.ZERO);
    mLog.add(new ArrayList<>(List.of(Z.ZERO)));
    final Z[] choose = mBlocks.binomial(n);
    // Apply F*x*d(log F)/dx = x*dF/dx in the factorial-scaled basis.
    for (int j = 1; j <= n; ++j) {
      final Z[] previous = mRows.get(n - j);
      final List<Z> log = mLog.get(j);
      final int upper = Math.min(max, j);
      for (int k = 1; k <= upper; ++k) {
        if (log.size() <= k) {
          log.add(logCoefficient(j, k));
        }
        final Z term = log.get(k);
        if (!term.isZero()) {
          final Z scale = term.multiply(choose[j]);
          for (int i = 0; i < previous.length && i + k <= max; ++i) {
            if (!previous[i].isZero()) {
              row[i + k] = row[i + k].add(scale.multiply(previous[i]));
            }
          }
        }
      }
    }
    for (int k = 1; k <= max; ++k) {
      row[k] = row[k].divide(n);
    }
    mRows.add(row);
  }

  /**
   * Count labeled partitions using block sizes no larger than s.
   * @param n number of labels
   * @param k number of marked blocks or sizes
   * @param s largest permissible size
   * @return the count
   */
  public Z count(final int n, final int k, final int s) {
    if (n == 0) {
      return k == 0 ? Z.ONE : Z.ZERO;
    }
    if (s <= 0 || k <= 0 || k > n) {
      return Z.ZERO;
    }
    if (mMode == Mode.ORDERED) {
      if ((long) k * s < n) {
        return Z.ZERO;
      }
      if (k == n) {
        return Z.ONE;
      }
    } else {
      if ((long) k * (k + 1L) / 2 > n) {
        return Z.ZERO;
      }
      if (s < n) {
        throw new IllegalArgumentException("Unbounded marked block sizes required");
      }
      while (mRows.size() <= n) {
        appendRow();
      }
      return mRows.get(n)[k];
    }
    return mCounts.get(n, k, Math.min(n, s));
  }
}
