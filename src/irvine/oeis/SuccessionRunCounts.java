package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Counts maximal nontrivial runs of rising or falling successions in permutations.
 * @author Gregory Morse
 */
public final class SuccessionRunCounts {
  private final int mLimit;
  private final List<Z[]> mRows = new ArrayList<>();
  private Z[][][] mState = {{{Z.ONE}}, {{Z.ZERO}}, {{Z.ZERO}}};

  /**
   * Choose the maximum tracked number of runs.
   * @param limit run limit
   */
  public SuccessionRunCounts(final int limit) {
    mLimit = limit;
    mRows.add(new Z[] {Z.ONE});
    mRows.add(new Z[] {Z.ONE});
  }

  private Z at(final int phase, final int runs, final int edges) {
    return runs >= 0 && runs < mState[phase].length && edges >= 0 && edges < mState[phase][runs].length
      ? mState[phase][runs][edges] : Z.ZERO;
  }

  private void advance() {
    final int n = mRows.size();
    final int runs = Math.min(mLimit, n / 2) + 1;
    final Z[][][] next = new Z[3][runs][n];
    final Z[] counts = new Z[runs];
    // On the path of consecutive labels, S is the exact set of
    // successions and T its superset in inclusion-exclusion. The
    // three phases encode the preceding edge in neither set, T only,
    // or both sets. A run of T gets two orientations on contraction.
    for (int k = 0; k < runs; ++k) {
      Z total = Z.ZERO;
      for (int q = 0; q < n; ++q) {
        final Z a = at(0, k, q).add(at(1, k, q)).add(at(2, k, q));
        final Z b = at(0, k, q - 1).multiply2().add(at(1, k, q - 1)).add(at(2, k, q - 1)).negate();
        final Z c = at(0, k - 1, q - 1).multiply2().add(at(1, k - 1, q - 1)).add(at(2, k, q - 1));
        next[0][k][q] = a;
        next[1][k][q] = b;
        next[2][k][q] = c;
        total = total.add(a.add(b).add(c).multiply(Functions.FACTORIAL.z(n - q)));
      }
      counts[k] = total;
    }
    mState = next;
    mRows.add(counts);
  }

  /**
   * Get a count by size and run number.
   * @param n number of labels
   * @param runs number of runs
   * @return count
   */
  public Z count(final int n, final int runs) {
    while (mRows.size() <= n) {
      advance();
    }
    final Z[] row = mRows.get(n);
    return runs >= 0 && runs < row.length ? row[runs] : Z.ZERO;
  }

  /**
   * Get the column for fixed run number, up to reversal on nontrivial rows.
   * @param runs positive run number
   * @return the column function
   */
  public Function<Long, Z> halfColumn(final int runs) {
    return n -> count(Math.toIntExact(n), runs).divide2();
  }
}
