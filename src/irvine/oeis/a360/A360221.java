package irvine.oeis.a360;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.Permutation;

/**
 * A360221 Minimum number of intercalates in an orthogonal diagonal Latin square of order n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A360221 extends LambdaSequence {

  // Intercalates of two rows are precisely their interchanged pairs.
  private static int cost(final int[] a, final int[] b) {
    int count = 0;
    for (int i = 0; i < a.length; ++i) {
      if (a[i] == b[i]) {
        return -1;
      }
      for (int j = 0; j < i; ++j) {
        if (a[i] == b[j] && a[j] == b[i]) {
          ++count;
        }
      }
    }
    return count;
  }

  private static final class Search {

    private final int mN;
    private final int[][] mRows;
    private final List<int[]> mPermutations = new ArrayList<>();
    private final List<int[]> mGroup = new ArrayList<>();
    private final List<List<Long>> mTransversals = new ArrayList<>();
    private final int[] mChoice;
    private final int[][][] mDomain;
    private final long[][][][] mCompatible;
    private final byte[][][][] mCost;
    private final long[][][] mPossible;
    private int mBest;

    private Search(final int n) {
      mN = n;
      mRows = new int[n][];
      mChoice = new int[n];
      mDomain = new int[n][][];
      mCompatible = new long[n][][][];
      mCost = new byte[n][][][];
      mPossible = new long[n + 1][n][];
      for (int k = 0; k < n; ++k) {
        mTransversals.add(new ArrayList<>());
      }
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        mPermutations.add(p.clone());
        int j = 0;
        while (j < n && p[j] == n - 1 - p[n - 1 - j]) {
          ++j;
        }
        if (j == n) {
          mGroup.add(p.clone());
        }
      }
    }

    // Normalize the main diagonal to the identity. Simultaneous row,
    // column and symbol permutations commuting with reversal preserve
    // this normalization and conjugate the second diagonal.
    private boolean canonical(final int[] d) {
      for (int i = 0; i < mN; ++i) {
        if (d[i] == i || d[i] == mN - 1 - i) {
          return false;
        }
      }
      // Transposition reverses d. Reflecting columns and renormalizing
      // replaces d by its inverse. Conjugation by reversal handles
      // the remaining reflections of the square.
      final int[] inverse = new int[mN];
      for (int i = 0; i < mN; ++i) {
        inverse[d[i]] = i;
      }
      return minimal(d, d, false) && minimal(d, d, true) && minimal(d, inverse, false) && minimal(d, inverse, true);
    }

    private boolean minimal(final int[] d, final int[] perm, final boolean reverse) {
      final int[] conjugate = new int[mN];
      for (final int[] p : mGroup) {
        for (int i = 0; i < mN; ++i) {
          conjugate[p[i]] = p[perm[reverse ? mN - 1 - i : i]];
        }
        for (int i = 0; i < mN; ++i) {
          if (conjugate[i] != d[i]) {
            if (conjugate[i] < d[i]) {
              return false;
            }
            break;
          }
        }
      }
      return true;
    }

    private int index(final int i) {
      return (i & 1) == 0 ? i / 2 : mN - 1 - i / 2;
    }

    private boolean valid(final int[] row, final int i, final int[] d) {
      if (row[i] != i || row[mN - 1 - i] != d[i]) {
        return false;
      }
      for (int j = 0; j < mN; ++j) {
        if (i != j && row[j] == j || i + j != mN - 1 && row[j] == d[mN - 1 - j]) {
          return false;
        }
      }
      return true;
    }

    // For each pair of rows record the allowed extensions and cost.
    private void prepare(final int[] d) {
      for (int i = 0; i < mN; ++i) {
        final List<int[]> rows = new ArrayList<>();
        for (final int[] p : mPermutations) {
          if (valid(p, index(i), d)) {
            rows.add(p);
          }
        }
        mDomain[i] = rows.toArray(new int[0][]);
        final int len = rows.size();
        mCompatible[i] = new long[len][mN][];
        mCost[i] = new byte[len][mN][];
        for (int depth = 0; depth <= i; ++depth) {
          mPossible[depth][i] = new long[(len + 63) / 64];
        }
        for (int j = 0; j < len; ++j) {
          mPossible[0][i][j >>> 6] |= 1L << j;
        }
      }
      for (int i = 0; i < mN; ++i) {
        for (int j = 0; j < mDomain[i].length; ++j) {
          for (int k = i + 1; k < mN; ++k) {
            final long[] allowed = new long[mPossible[0][k].length];
            final byte[] costs = new byte[mDomain[k].length];
            mCompatible[i][j][k] = allowed;
            mCost[i][j][k] = costs;
            for (int r = 0; r < costs.length; ++r) {
              final int c = cost(mDomain[i][j], mDomain[k][r]);
              if (c >= 0 && c < mBest) {
                allowed[r >>> 6] |= 1L << r;
                costs[r] = (byte) c;
              }
            }
          }
        }
      }
    }

    // Each symbol of a diagonal mate occupies a transversal meeting
    // each diagonal once. Group by its main-diagonal cell.
    private void transversals(final int i, final int cols, final int symbols, final int main, final boolean other, final long cells) {
      if (i == mN) {
        if (main >= 0 && other) {
          mTransversals.get(main).add(cells);
        }
        return;
      }
      for (int j = 0; j < mN; ++j) {
        final int bit = 1 << mRows[i][j];
        final boolean secondary = i + j == mN - 1;
        if ((cols & (1 << j)) == 0 && (symbols & bit) == 0 && (i != j || main < 0) && (!secondary || !other)) {
          transversals(i + 1, cols | (1 << j), symbols | bit, i == j ? i : main, other || secondary, cells | (1L << (mN * i + j)));
        }
      }
    }

    private boolean cover(final int i, final long used) {
      if (i == mN) {
        return true;
      }
      for (final long cells : mTransversals.get(i)) {
        if ((used & cells) == 0 && cover(i + 1, used | cells)) {
          return true;
        }
      }
      return false;
    }

    private boolean extend(final int i, final int j) {
      for (int k = i + 1; k < mN; ++k) {
        final long[] dest = mPossible[i + 1][k];
        long any = 0;
        for (int b = 0; b < dest.length; ++b) {
          dest[b] = mPossible[i][k][b] & mCompatible[i][j][k][b];
          any |= dest[b];
        }
        if (any == 0) {
          return false;
        }
      }
      return true;
    }

    private void search(final int i, final int total) {
      if (i == mN) {
        for (final List<Long> row : mTransversals) {
          row.clear();
        }
        transversals(0, 0, 0, -1, false, 0);
        if (cover(0, 0)) {
          mBest = total;
        }
        return;
      }
      final long[] choices = mPossible[i][i];
      for (int b = 0; b < choices.length; ++b) {
        for (long bits = choices[b]; bits != 0; bits &= bits - 1) {
          final int j = b * 64 + Long.numberOfTrailingZeros(bits);
          int c = total;
          for (int k = 0; k < i && c < mBest; ++k) {
            c += mCost[k][mChoice[k]][i][j];
          }
          if (c < mBest && extend(i, j)) {
            mRows[index(i)] = mDomain[i][j];
            mChoice[i] = j;
            search(i + 1, c);
          }
        }
      }
    }

    private Z minimum() {
      final int max = mN * mN * (mN - 1) / 4;
      for (int bound = 3; ; bound *= 2) {
        mBest = bound;
        for (final int[] d : mPermutations) {
          if (canonical(d)) {
            prepare(d);
            search(0, 0);
          }
        }
        if (mBest < bound) {
          return Z.valueOf(mBest);
        }
        if (bound > max) {
          return Z.ZERO;
        }
      }
    }
  }

  /**
   * Search without cached terms.
   * @param n order
   * @return the minimum, or zero when no pair exists
   */
  public static Z compute(final long n) {
    if (n < 1 || n > 9) {
      throw new UnsupportedOperationException("no further terms known");
    }
    // Odd orders 5, 7 and 9 admit the affine pair x + cy, x - cy
    // over the finite field, where c is neither 0 nor 1 nor -1.
    // These are intercalate-free since the characteristic is odd.
    // Order 3 has no diagonal Latin square; order 1 has no 2-by-2.
    return (n & 1) == 1 ? Z.ZERO : new Search((int) n).minimum();
  }

  /** Construct the sequence. */
  public A360221() {
    super(1, A360221::compute);
  }
}
