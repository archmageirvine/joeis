package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts rooted unordered trees with restrictions on their positive outdegrees.
 * @author Gregory Morse
 */
public final class RootedTreeDegreeCounts {

  private RootedTreeDegreeCounts() {
  }

  /**
   * Rooted unordered trees with all nonzero outdegrees odd.
   */
  public static class Odd extends Sequence1 {
    private final List<Z> mCounts = new ArrayList<>(List.of(Z.ZERO));
    private final List<Z> mMultisets = new ArrayList<>(List.of(Z.ONE));
    private final List<Z> mSigned = new ArrayList<>(List.of(Z.ONE));
    private final List<Z> mSlope = new ArrayList<>(List.of(Z.ZERO));
    private final List<Z> mSignedSlope = new ArrayList<>(List.of(Z.ZERO));

    @Override
    public Z next() {
      final int n = mCounts.size();
      if (n == 1) {
        mCounts.add(Z.ONE);
        return Z.ONE;
      }
      final int size = n - 1;
      Z unsignedSlope = Z.ZERO;
      Z signedSlope = Z.ZERO;
      for (int d = 1; d <= size; ++d) {
        if (size % d == 0) {
          final Z term = mCounts.get(d).multiply(d);
          unsignedSlope = unsignedSlope.add(term);
          signedSlope = (size / d & 1) == 0 ? signedSlope.add(term) : signedSlope.subtract(term);
        }
      }
      mSlope.add(unsignedSlope);
      mSignedSlope.add(signedSlope);
      // Differentiate the two child-multiset products (1-x^d)^(-a(d))
      // and (1+x^d)^(-a(d)). Their half difference selects odd cardinality.
      Z u = Z.ZERO;
      Z v = Z.ZERO;
      for (int k = 1; k <= size; ++k) {
        u = u.add(mSlope.get(k).multiply(mMultisets.get(size - k)));
        v = v.add(mSignedSlope.get(k).multiply(mSigned.get(size - k)));
      }
      u = u.divide(size);
      v = v.divide(size);
      mMultisets.add(u);
      mSigned.add(v);
      final Z count = u.subtract(v).divide2();
      mCounts.add(count);
      return count;
    }
  }

  /** Rooted unordered trees with a common nonzero outdegree. */
  public static final class Uniform {
    private static final class Arity {
      private final int mK;
      private final List<Z[]> mH = new ArrayList<>();

      private Arity(final int k) {
        mK = k;
        final Z[] row = new Z[k + 1];
        Arrays.fill(row, Z.ONE);
        mH.add(row);
      }

      private Z count(final int n) {
        while (mH.size() < n) {
          final int s = mH.size();
          final Z[] row = new Z[mK + 1];
          row[0] = Z.ZERO;
          // H[j][s] counts multisets of j children with s internal
          // nodes. A child of size r>0 is obtained from H[k][r-1].
          for (int j = 1; j <= mK; ++j) {
            Z value = Z.ZERO;
            for (int d = 1; d <= j; ++d) {
              value = value.add(row[j - d]);
              for (int r = 1; r <= s / d; ++r) {
                value = value.add(mH.get(r - 1)[mK].multiply(mH.get(s - d * r)[j - d]));
              }
            }
            row[j] = value.divide(j);
          }
          mH.add(row);
        }
        return mH.get(n - 1)[mK];
      }
    }

    private final Map<Integer, Arity> mArities = new HashMap<>();

    /**
     * Count rooted trees with a given size and arity.
     * @param n number of vertices
     * @param k common positive outdegree, or zero for the singleton
     * @return the number of trees
     */
    public Z count(final int n, final int k) {
      if (n == 1) {
        return k == 0 ? Z.ONE : Z.ZERO;
      }
      if (n <= 0 || k <= 0 || (n - 1) % k != 0) {
        return Z.ZERO;
      }
      final int internal = (n - 1) / k;
      return k == 1 || internal <= 1 ? Z.ONE : mArities.computeIfAbsent(k, Arity::new).count(internal);
    }
  }

  /** Rooted unordered trees with pairwise distinct positive outdegrees. */
  public static final class Distinct {
    private Z[] mCounts = {Z.ZERO, Z.ONE};

    /**
     * Count rooted trees with a given size.
     * @param index number of vertices
     * @return the number of trees
     */
    public Z count(final long index) {
      final int n = Math.toIntExact(index);
      if (n >= mCounts.length) {
        compute(Math.max(n, Math.multiplyExact(mCounts.length - 1, 2)));
      }
      return mCounts[n];
    }

    private void compute(final int limit) {
      int max = 0;
      while ((max + 1L) * (max + 2) / 2 < limit) {
        ++max;
      }
      // For a set D of distinct full outdegrees, the internal vertices
      // are labelled by D; attaching the remaining leaves is forced.
      // For internal outdegrees c(d) <= d, the rooted labelled skeletons
      // number (|D|-1)! / product c(d)!, by the Prüfer degree formula.
      final Z[][][] dp = new Z[limit][max + 1][max];
      dp[0][0][0] = Z.ONE;
      for (int d = 1; d < limit; ++d) {
        for (int s = limit - 1; s >= d; --s) {
          for (int m = 1; m <= max && m * (m + 1) / 2 <= s; ++m) {
            final Z[] from = dp[s - d][m - 1];
            final Z[] to = dp[s][m];
            for (int j = 0; j < max; ++j) {
              if (from[j] != null) {
                for (int c = 0; c <= d && j + c < max; ++c) {
                  final Z value = from[j].multiply(Binomial.binomial(j + c, c));
                  to[j + c] = to[j + c] == null ? value : to[j + c].add(value);
                }
              }
            }
          }
        }
      }
      mCounts = new Z[limit + 1];
      mCounts[0] = Z.ZERO;
      mCounts[1] = Z.ONE;
      for (int s = 1; s < limit; ++s) {
        Z count = Z.ZERO;
        for (int m = 1; m <= max; ++m) {
          final Z value = dp[s][m][m - 1];
          if (value != null) {
            count = count.add(value);
          }
        }
        mCounts[s + 1] = count;
      }
    }
  }
}
