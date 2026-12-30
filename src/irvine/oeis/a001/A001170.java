package irvine.oeis.a001;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001170 Number of board-pair-pile polyominoes with n cells.
 * @author Gregory Morse
 */
public class A001170 extends Sequence1 {

  // Expose one or two runs in the last column. In the latter case
  // they may still be in distinct components. No component may
  // disappear from the frontier before the last column.
  private final int mExtra;
  private Z[] mTerms = new Z[1];
  private int mN = 0;

  protected A001170(final int extra) {
    // A run contacts one more site in the next column on the hexagonal lattice.
    mExtra = extra;
  }

  /** Construct the sequence. */
  public A001170() {
    this(0);
  }

  private static Z[] zeros(final int size) {
    final Z[] res = new Z[size];
    Arrays.fill(res, Z.ZERO);
    return res;
  }

  private static Z[][] matrix(final int size) {
    final Z[][] res = new Z[size][];
    for (int k = 0; k < size; ++k) {
      res[k] = zeros(size);
    }
    return res;
  }

  // Marginals suffice: span, gap, and one run together with its gap.
  // Reflection interchanges the two runs, so only store the lower one.
  private static final class Frontier {
    private final Z[] mSpan;
    private final Z[] mGap;
    private final Z[][] mRun;

    private Frontier(final int size) {
      mSpan = zeros(size);
      mGap = zeros(size);
      mRun = matrix(size);
    }

    private void add(final int a, final int g, final int b, final Z count) {
      final int w = a + g + b;
      mSpan[w] = mSpan[w].add(count);
      if (g > 0) {
        mGap[g] = mGap[g].add(count);
        mRun[a][g] = mRun[a][g].add(count);
      }
    }
  }

  private static Z add(final Z sum, final Z value, final int shifts) {
    return shifts <= 0 ? sum : sum.add(value.multiply(shifts));
  }

  private void extend(final Frontier connected, final Frontier separate, final Frontier[] c, final Frontier[] s, final int used) {
    final int limit = c.length - 1;
    final int left = limit - used;
    final Z[] one = zeros(left + 1);
    final Z[] bridge = zeros(left + 1);
    final Z[] span = zeros(limit + 1);
    final Z[] gap = zeros(limit + 1);
    final Z[] reverse = zeros(limit + 1);
    final Z[] inside = zeros(limit + 1);
    for (int k = 1; k <= limit; ++k) {
      for (int j = 1; j <= limit; ++j) {
        if (j <= left) {
          // A single new run must touch each old component.
          one[j] = add(one[j], connected.mSpan[k], k + j + mExtra - 1);
          one[j] = add(one[j], connected.mGap[k].negate(), k - mExtra - j + 1);
          bridge[j] = add(bridge[j], separate.mGap[k], j + mExtra - k - 1);
        }
        // Both new runs touch the connected frontier: start with
        // their overlap with its hull, then add back double misses.
        span[j] = add(span[j], connected.mSpan[k], k + mExtra - j - 1);
        gap[j] = add(gap[j], connected.mGap[k], k - mExtra - j + 1);
        // Interchange old and new to count both old runs touching.
        reverse[j] = add(reverse[j], separate.mGap[k], j + mExtra - k - 1);
        inside[j] = add(inside[j], separate.mSpan[k], j - mExtra - k + 1);
      }
    }
    final Z[][] miss = matrix(limit + 1);
    final Z[][] join = matrix(limit + 1);
    final Z[][] back = matrix(limit + 1);
    for (int a = 1; a < used; ++a) {
      for (int g = 1; g + a < limit; ++g) {
        final Z f = connected.mRun[a][g];
        final Z h = separate.mRun[a][g];
        if (!f.isZero() || !h.isZero()) {
          for (int l = 1; l < left; ++l) {
            for (int d = 1; d + l < limit; ++d) {
              // Subtract shifts putting one run wholly inside the gap.
              miss[l][d] = add(miss[l][d], f, Math.min(g - mExtra + 1 - l, g + a - d - l));
              back[l][d] = add(back[l][d], h, Math.min(d - mExtra + 1 - a, d + l - g - a));
              // Three contacts link all four runs into one component.
              join[l][d] = add(join[l][d], h, Math.min(a + mExtra - 1 - d, l + mExtra - 1 - g));
            }
          }
        }
      }
    }
    for (int w = 1; w <= left; ++w) {
      final int n = used + w;
      c[n].add(w, 0, 0, one[w].add(bridge[w]));
      for (int l = 1; l < w; ++l) {
        final int r = w - l;
        for (int d = 1; d + w <= limit; ++d) {
          final Z both = span[d].add(gap[w + d]).subtract(miss[l][d]).subtract(miss[r][d]);
          final Z linked = join[l][d].add(join[r][d]);
          if (d <= used) {
            c[n].add(l, d, r, both.add(linked));
          }
          if (d + 2 - mExtra <= limit - n) {
            final Z covered = reverse[w + d].add(inside[d]).subtract(back[l][d]).subtract(back[r][d]);
            s[n].add(l, d, r, one[l].add(one[r]).subtract(both.multiply2()).add(covered).subtract(linked));
          }
        }
      }
    }
  }

  private Z[] count(final int limit) {
    final Z[] res = zeros(limit + 1);
    final Frontier[] c = new Frontier[limit + 1];
    final Frontier[] s = new Frontier[limit + 1];
    for (int n = 1; n <= limit; ++n) {
      c[n] = new Frontier(limit + 1);
      s[n] = new Frontier(limit + 1);
      c[n].add(n, 0, 0, Z.ONE);
      // A gap d needs at least d + 2 - mExtra further cells to close.
      for (int a = 1; a < n; ++a) {
        for (int d = 1; d + 2 - mExtra <= limit - n; ++d) {
          s[n].add(a, d, n - a, Z.ONE);
        }
      }
    }
    for (int n = 1; n <= limit; ++n) {
      for (final Z v : c[n].mSpan) {
        res[n] = res[n].add(v);
      }
      if (n < limit) {
        extend(c[n], s[n], c, s, n);
      }
    }
    return res;
  }

  @Override
  public Z next() {
    if (++mN == mTerms.length) {
      mTerms = count(mN + 7);
    }
    return mTerms[mN];
  }
}
