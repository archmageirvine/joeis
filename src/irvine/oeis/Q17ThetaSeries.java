package irvine.oeis;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;

/**
 * Theta series of the two 17-dimensional Q(6) lattices with glue index 6.
 * @author Gregory Morse
 */
public class Q17ThetaSeries extends Sequence0 {

  // First rows of the circulant Gram matrices (A015161 and A015165).
  private static final int[] GRAM = {17, -1, -1, -1, -7, -1, -7, 5, 5, 5, 5, -7, -1, -7, -1, -1, -1};
  private static final int[] PRIME_GRAM = {11, 2, 2, -4, -4, -7, -1, 2, 5, 5, 2, -1, -7, -4, -4, 2, 2};

  // Orthogonal frames F: take mutually orthogonal vectors of norm 24 (resp. 12)
  // and complete in their integral orthogonal complement. Directly checkable:
  // F G F^T is diagonal, with entries 24^12,96,48,48,32,48 (resp. 12^15,8,24).
  // The diagonal of the row Hermite normal form of F gives the digit bounds
  // for representatives of Z^17 / rowspan_Z(F); trailing ones are omitted.
  private static final int[] BOUNDS = {8, 4, 8, 8, 4, 2, 2, 2, 1, 2};
  private static final int[] PRIME_BOUNDS = {8, 2, 4, 2, 1, 4, 2, 2, 2, 2, 2};
  private static final int[][] FRAME = {
    {0, 1, -1, 0, -1, 1, -1, 0, -1, 0, 0, 1, 0, 0, 0, 0, 1},
    {0, 1, 1, 1, 0, 0, 0, 1, 1, 0, -1, 0, 0, 1, 1, 0, 0},
    {0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 1, 1, 1, 0, 0, 0, 0},
    {1, 0, 0, 0, 1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0},
    {1, 0, 1, -1, 1, -1, 0, -1, 0, -1, 0, 0, 0, 0, 0, 1, 0},
    {1, 0, 0, 0, 1, 1, 1, 0, 0, 1, 0, 1, 0, 0, -1, 1, 0},
    {1, -1, 0, -1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, -1, 0, 0},
    {1, 1, 1, 0, 0, 1, 1, 0, 0, -1, 0, 0, 1, 0, 0, 0, 1},
    {1, 0, -1, -1, -1, 0, 0, 0, -2, -1, -1, 1, 0, 0, -1, 0, 0},
    {1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 1, 0, 1},
    {0, 0, 0, 1, 1, 1, 0, 0, -1, 0, 0, 0, -1, -1, -1, 0, 1},
    {1, 1, 1, 0, 0, 0, 1, 1, 0, 0, 0, 0, 0, 1, 0, 0, 0},
    {0, -2, -1, 0, 1, -1, 0, -4, 0, -1, 2, -1, -1, -2, 1, 1, 2},
    {0, 1, -1, -2, -1, 0, 2, 0, 0, -2, 0, 0, 2, -1, -1, -3, 0},
    {0, 1, 0, 0, 0, -1, 0, 0, 0, -1, 0, -1, 1, 1, 0, 0, 0},
    {0, 0, 1, 0, -1, -1, 0, 0, 0, -1, -2, -1, -1, 0, -1, -1, -2},
    {0, 0, 1, 0, -1, -1, 0, 0, 0, 1, 0, 1, 1, 2, 1, 1, 0},
  };
  private static final int[][] PRIME_FRAME = {
    {2, 2, 0, -2, -2, 1, 2, 1, -1, -2, -1, 1, 2, 1, -1, -2, -1},
    {1, 2, 0, -2, -1, 0, 2, 1, -1, -1, -1, 1, 1, 1, -1, -2, 0},
    {0, 0, 1, 0, 0, -1, 0, 0, 0, 0, -1, 0, 0, 0, 1, 0, 0},
    {0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0},
    {1, 0, 0, 0, 1, 1, 0, 0, 0, 1, 0, 0, 1, 0, 0, 0, 1},
    {0, 2, 1, 0, -2, -2, 1, 2, 1, -1, -2, -1, 2, 2, 0, -1, -2},
    {2, 1, -1, -1, 0, 2, 2, 0, -1, -1, 1, 2, 1, -1, -1, 0, 1},
    {1, 0, -1, -2, -1, 1, 1, 0, -2, -2, 0, 1, 1, -1, -2, -1, 1},
    {1, 0, 0, 0, -1, 0, 1, 1, 0, -1, -1, 1, 1, 0, -1, -1, 0},
    {1, 1, 1, -1, -1, 0, 1, 2, 0, -1, 0, 1, 2, 1, 0, -1, 0},
    {0, 1, 0, -1, 0, 0, 1, 1, 0, -1, -1, 1, 1, 0, -1, -1, 0},
    {0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, -1, 0, 0, 0, 0, -1},
    {0, 1, 1, -1, -2, -1, 0, 1, 1, -1, -2, -1, 1, 1, 0, -2, -2},
    {2, 1, -1, -1, 0, 1, 1, 0, -1, -2, 0, 1, 1, 0, -2, -1, 1},
    {1, -1, -2, -1, 1, 2, 1, -2, -2, 0, 2, 2, 0, -2, -2, 1, 2},
    {1, -1, -2, -1, 1, 1, 0, -1, -2, 0, 1, 1, 0, -2, -1, 0, 1},
    {-1, 1, 2, 1, -1, -1, 0, 1, 0, 0, -1, -1, 0, 0, 1, 0, -1},
  };

  private final Map<int[], Integer> mProfiles = new TreeMap<>(Arrays::compare);
  private final int mDen;
  private Z[] mCounts = {};
  private int mN = -1;

  /**
   * Construct the series for the ordinary or primed lattice.
   * @param prime select the primed lattice
   */
  protected Q17ThetaSeries(final boolean prime) {
    final int[][] frame = prime ? PRIME_FRAME : FRAME;
    final int[] gram = prime ? PRIME_GRAM : GRAM;
    final int[][] proj = new int[17][17];
    final int[] norm = new int[17];
    for (int i = 0; i < 17; ++i) {
      for (int j = 0; j < 17; ++j) {
        for (int k = 0; k < 17; ++k) {
          proj[i][j] += gram[(i + 17 - k) % 17] * frame[j][k];
        }
        norm[j] += proj[i][j] * frame[j][i];
      }
    }
    mDen = prime ? 24 : 96;
    collect(prime ? PRIME_BOUNDS : BOUNDS, proj, norm, new int[17], 0);
  }

  private void collect(final int[] bounds, final int[][] proj, final int[] norm, final int[] x, final int k) {
    if (k == bounds.length) {
      // Only the multiset of (axis norm, unsigned residue) pairs matters.
      final int[] key = new int[17];
      for (int j = 0; j < 17; ++j) {
        final int r = Math.abs(x[j] % norm[j]);
        key[j] = 100 * norm[j] + Math.min(r, norm[j] - r);
      }
      Arrays.sort(key);
      mProfiles.merge(key, 1, Integer::sum);
    } else {
      for (int i = 0; i < bounds[k]; ++i) {
        collect(bounds, proj, norm, x, k + 1);
        for (int j = 0; j < 17; ++j) {
          x[j] += proj[k][j];
        }
      }
      for (int j = 0; j < 17; ++j) {
        x[j] -= bounds[k] * proj[k][j];
      }
    }
  }

  private void add(final int[] profile, final int multiplicity) {
    // Each axis contributes (r+d*k)^2/d. Sum the fractional shifts before
    // convolving the integral differences d*k^2 + 2*r*k.
    int shift = 0;
    for (final int pair : profile) {
      final int r = pair % 100;
      shift += r * r * (mDen / (pair / 100));
    }
    final int base = shift / mDen;
    if (base >= mCounts.length) {
      return;
    }
    final Z[] a = new Z[mCounts.length - base];
    a[0] = Z.valueOf(multiplicity);
    for (final int pair : profile) {
      final int d = pair / 100;
      final int r = pair % 100;
      for (int j = a.length - 1; j >= 0; --j) {
        if (a[j] != null) {
          final Z value = a[j];
          for (int k = 1; j + k * (d * k - 2 * r) < a.length; ++k) {
            final int lo = j + k * (d * k - 2 * r);
            final int hi = lo + 4 * k * r;
            a[lo] = a[lo] == null ? value : a[lo].add(value);
            if (hi < a.length) {
              a[hi] = a[hi] == null ? value : a[hi].add(value);
            }
          }
        }
      }
    }
    for (int j = 0; j < a.length; ++j) {
      if (a[j] != null) {
        mCounts[base + j] = mCounts[base + j].add(a[j]);
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      mCounts = new Z[Math.max(64, 2 * mN)];
      Arrays.fill(mCounts, Z.ZERO);
      mProfiles.forEach(this::add);
    }
    return mCounts[mN];
  }
}
