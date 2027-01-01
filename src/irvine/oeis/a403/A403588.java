package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403588 Number of isomorphism classes of magmas on {0, ..., n-1} whose operation has the form x*y = (a*x + b*y + c) mod n with a, b, c in {0, ..., n-1}.
 * @author Sean A. Irvine
 */
public class A403588 extends Sequence1 {

  private int mN = 0;

  /**
   * An invariant of a row or column under arbitrary symbol permutations.
   * Returns the sorted multiplicities of its output values.
   */
  private static String frequencySignature(final int[] values) {
    final int[] counts = new int[values.length];
    for (final int v : values) {
      ++counts[v];
    }
    Arrays.sort(counts);
    final StringBuilder sb = new StringBuilder();
    for (int i = counts.length - 1; i >= 0 && counts[i] != 0; --i) {
      sb.append(counts[i]).append(',');
    }
    return sb.toString();
  }

  /**
   * Isomorphism invariants and element colours.
   */
  private static final class Invariants {
    final String mKey;
    final String[] mColor;

    Invariants(final int[][] t) {
      final int n = t.length;
      final String[] rows = new String[n];
      final String[] cols = new String[n];
      mColor = new String[n];
      final int[] outputCounts = new int[n];
      int idempotents = 0;

      for (int i = 0; i < n; ++i) {
        final int[] row = t[i].clone();
        final int[] col = new int[n];
        for (int j = 0; j < n; ++j) {
          col[j] = t[j][i];
          ++outputCounts[t[i][j]];
        }
        rows[i] = frequencySignature(row);
        cols[i] = frequencySignature(col);
        if (t[i][i] == i) {
          ++idempotents;
        }
        mColor[i] = rows[i] + "/" + cols[i] + "/" + (t[i][i] == i ? "1" : "0");
      }

      Arrays.sort(rows);
      Arrays.sort(cols);

      final int[] sortedCounts = outputCounts.clone();
      Arrays.sort(sortedCounts);

      final StringBuilder sb = new StringBuilder();
      sb.append(idempotents).append('|');
      for (final String s : rows) {
        sb.append(s).append(';');
      }
      sb.append('|');
      for (final String s : cols) {
        sb.append(s).append(';');
      }
      sb.append('|');
      for (final int v : sortedCounts) {
        sb.append(v).append(',');
      }
      mKey = sb.toString();
    }
  }

  /**
   * Tests whether two operation tables are isomorphic.
   */
  private static final class Isomorphism {

    private final int[][] mA;
    private final int[][] mB;
    private final int mN;
    private final String[] mColorA;
    private final String[] mColorB;

    // Forward and inverse partial permutations.
    private final int[] mMap;
    private final int[] mInverse;

    // Sources assigned since the beginning of the search.
    private final int[] mTrail;
    private int mTrailSize = 0;

    Isomorphism(final int[][] a, final int[][] b, final String[] colorA, final String[] colorB) {
      mA = a;
      mB = b;
      mN = a.length;
      mColorA = colorA;
      mColorB = colorB;
      mMap = new int[mN];
      mInverse = new int[mN];
      Arrays.fill(mMap, -1);
      Arrays.fill(mInverse, -1);
      mTrail = new int[mN];
    }

    /**
     * Add one assignment to the partial permutation.
     */
    private boolean put(final int x, final int y) {
      if (mMap[x] >= 0) {
        return mMap[x] == y;
      }
      if (mInverse[y] >= 0 || !mColorA[x].equals(mColorB[y])) {
        return false;
      }
      mMap[x] = y;
      mInverse[y] = x;
      mTrail[mTrailSize++] = x;
      return true;
    }

    /**
     * Force the image of an operation result.
     */
    private boolean force(final int x, final int y) {
      return put(x, y);
    }

    /**
     * Propagate all consequences of assignments made since start.
     *
     * If f(x)=y and f(z)=w, then necessarily
     *
     * f(A(x,z)) = B(y,w)
     * f(A(z,x)) = B(w,y).
     */
    private boolean propagate(final int start) {
      for (int pos = start; pos < mTrailSize; ++pos) {
        final int x = mTrail[pos];
        final int y = mMap[x];
        for (int z = 0; z < mN; ++z) {
          final int w = mMap[z];
          if (w >= 0) {
            if (!force(mA[x][z], mB[y][w]) || !force(mA[z][x], mB[w][y])) {
              return false;
            }
          }
        }
      }
      return true;
    }

    /**
     * Check the consequences of pairing x with y against all
     * assignments already present.
     */
    private boolean compatible(final int x, final int y) {
      for (int z = 0; z < mN; ++z) {
        final int w = mMap[z];
        if (w >= 0) {
          final int r1 = mA[x][z];
          final int s1 = mB[y][w];
          if ((mMap[r1] >= 0 && mMap[r1] != s1) || (mInverse[s1] >= 0 && mInverse[s1] != r1)) {
            return false;
          }

          final int r2 = mA[z][x];
          final int s2 = mB[w][y];
          if ((mMap[r2] >= 0 && mMap[r2] != s2) || (mInverse[s2] >= 0 && mInverse[s2] != r2)) {
            return false;
          }
        }
      }
      return true;
    }

    /**
     * Undo assignments made after a given trail position.
     */
    private void rollback(final int mark) {
      while (mTrailSize > mark) {
        final int x = mTrail[--mTrailSize];
        mInverse[mMap[x]] = -1;
        mMap[x] = -1;
      }
    }

    /**
     * Backtracking search with constraint propagation.
     */
    private boolean search() {
      if (mTrailSize == mN) {
        return true;
      }

      // Choose the unmapped element with the fewest available images.
      int bestX = -1;
      int bestCount = mN + 1;

      for (int x = 0; x < mN; ++x) {
        if (mMap[x] < 0) {
          int count = 0;
          for (int y = 0; y < mN; ++y) {
            if (mInverse[y] < 0 && mColorA[x].equals(mColorB[y]) && compatible(x, y)) {
              ++count;
            }
          }
          if (count == 0) {
            return false;
          }
          if (count < bestCount) {
            bestCount = count;
            bestX = x;
            if (count == 1) {
              break;
            }
          }
        }
      }

      for (int y = 0; y < mN; ++y) {
        if (mInverse[y] < 0 && mColorA[bestX].equals(mColorB[y]) && compatible(bestX, y)) {
          final int mark = mTrailSize;
          if (put(bestX, y) && propagate(mark) && search()) {
            return true;
          }
          rollback(mark);
        }
      }
      return false;
    }

    boolean isomorphic() {
      return search();
    }
  }

  /**
   * Greatest common divisor.
   */
  private static int gcd(final int a, final int b) {
    return Math.abs(Functions.GCD.i(a, b));
  }

  /**
   * Construct an affine magma.
   */
  private static int[][] table(final int n, final int a, final int b, final int c) {
    final int[][] t = new int[n][n];
    for (int x = 0; x < n; ++x) {
      for (int y = 0; y < n; ++y) {
        t[x][y] = (a * x + b * y + c) % n;
      }
    }
    return t;
  }

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ONE;
    }

    // Invariant key -> previously discovered representatives.
    final Map<String, List<int[][]>> representatives = new HashMap<>();

    int answer = 0;
    for (int a = 0; a < mN; ++a) {
      for (int b = 0; b < mN; ++b) {
        // Translation equivalence makes c equivalent modulo d.
        final int d = gcd(mN, 1 - a - b);
        for (int c = 0; c < d; ++c) {
          final int[][] t = table(mN, a, b, c);
          final Invariants inv = new Invariants(t);
          final List<int[][]> reps = representatives.computeIfAbsent(inv.mKey, k -> new ArrayList<>());
          boolean found = false;
          for (final int[][] rep : reps) {
            if (new Isomorphism(t, rep, inv.mColor, new Invariants(rep).mColor).isomorphic()) {
              found = true;
              break;
            }
          }
          if (!found) {
            reps.add(t);
            ++answer;
          }
        }
      }
    }
    return Z.valueOf(answer);
  }
}
