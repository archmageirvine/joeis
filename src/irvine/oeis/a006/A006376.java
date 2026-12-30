package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A006376 Number of indecomposable positive definite ternary quadratic forms of determinant n.
 * @author Gregory Morse
 */
public class A006376 extends Sequence1 {

  // Conway's conorms: a nonnegative weighting of the Fano plane with
  // at least one zero, modulo changes of basis. Put a basis first.
  private static final int[] POINTS = {1, 2, 4, 3, 5, 6, 7};
  private static final int[][] BASES = bases();
  private final boolean mIndecomposable;
  private final int[] mWeight = new int[8];
  private long[] mCounts = new long[1];
  private int mN = 0;

  private static int[][] bases() {
    final int[][] res = new int[168][];
    int n = 0;
    for (int i = 1; i <= 7; ++i) {
      for (int j = 1; j <= 7; ++j) {
        for (int k = 1; k <= 7; ++k) {
          if (i != j && i != k && j != k && (i ^ j) != k) {
            res[n++] = new int[] {i, j, k, i ^ j, i ^ k, j ^ k, i ^ j ^ k};
          }
        }
      }
    }
    return res;
  }

  protected A006376(final boolean indecomposable) {
    mIndecomposable = indecomposable;
  }

  /** Construct the sequence. */
  public A006376() {
    this(true);
  }

  private boolean canonical() {
    for (final int[] basis : BASES) {
      for (int i = 0; i < POINTS.length; ++i) {
        final int cmp = mWeight[basis[i]] - mWeight[POINTS[i]];
        if (cmp > 0) {
          return false;
        }
        if (cmp < 0) {
          break;
        }
      }
    }
    return true;
  }

  private boolean accept() {
    if (mIndecomposable) {
      // No basis element may be a bridge of the weighted superbase graph.
      int mask = 0;
      for (int i = 3; i < POINTS.length; ++i) {
        if (mWeight[POINTS[i]] != 0) {
          mask |= POINTS[i];
        }
      }
      return mask == 7;
    }
    // Properly primitive: content one and some odd diagonal entry.
    int parity = 0;
    int gcd = 0;
    for (final int p : POINTS) {
      gcd = Functions.GCD.i(gcd, mWeight[p]);
      if ((mWeight[p] & 1) != 0) {
        parity ^= p;
      }
    }
    return gcd == 1 && parity != 0;
  }

  private void search(final int pos, final int det, final boolean zero) {
    if (pos == POINTS.length) {
      if (zero && accept() && canonical()) {
        ++mCounts[det];
      }
      return;
    }
    final int p = POINTS[pos];
    if (pos < 3) {
      final int max = (mCounts.length - 1) / det;
      final int bound = pos == 0 ? max : Math.min(max, mWeight[POINTS[pos - 1]]);
      for (int t = 1; t <= bound; ++t) {
        mWeight[p] = t;
        search(pos + 1, det * t, false);
      }
      return;
    }
    // The determinant is the sum of products over unordered bases.
    long step = 0;
    for (int i = 0; i < pos; ++i) {
      for (int j = 0; j < i; ++j) {
        if ((POINTS[i] ^ POINTS[j]) != p) {
          step += (long) mWeight[POINTS[i]] * mWeight[POINTS[j]];
        }
      }
    }
    // Lexicographic maximality bounds each remaining weight.
    final int bound = pos == 3 ? mWeight[2] : mWeight[4];
    long d = det;
    for (int t = 0; t <= bound && d < mCounts.length; ++t, d += step) {
      mWeight[p] = t;
      search(pos + 1, (int) d, zero || t == 0);
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new long[Math.multiplyExact(2, mN)];
      search(0, 1, false);
    }
    return Z.valueOf(mCounts[mN]);
  }
}
