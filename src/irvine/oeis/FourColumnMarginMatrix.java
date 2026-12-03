package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts bounded four-column matrices with row sums 4 and equal column sums.
 * @author Gregory Morse
 */
public class FourColumnMarginMatrix extends Sequence1 {

  private final int mBound;
  private final List<Z[][][]> mCentral = new ArrayList<>();
  private final int[] mSpans = new int[5];
  private int mN;

  /**
   * Construct the sequence.
   * @param bound maximum entry, between 2 and 4
   */
  protected FourColumnMarginMatrix(final int bound) {
    mBound = bound;
    for (int u = 0; u < mSpans.length; ++u) {
      mSpans[u] = Math.min(bound, u) - Math.max(0, u - bound);
    }
    mCentral.add(new Z[][][] {{{Z.ONE}}});
  }

  private void extend(final int degree) {
    final Z[][][] cur = new Z[(mBound >= 4 ? degree / 2 : 0) + 1][][];
    final Z[][][] prev = mCentral.get(degree - 1);
    final Z[][][] prev2 = degree >= 2 ? mCentral.get(degree - 2) : null;
    // Central coefficients of (1+x)^(2a)(1+x+x^2)^b(1+x^2)^c(1+x+...+x^4)^d.
    // The total half-degree determines a, so only b, c and d need to be stored.
    for (int d = 0; d < cur.length; ++d) {
      cur[d] = new Z[(mBound >= 3 ? degree - 2 * d : 0) + 1][];
      for (int c = 0; c < cur[d].length; ++c) {
        cur[d][c] = new Z[degree - 2 * d - c + 1];
        for (int b = 0; b < cur[d][c].length; ++b) {
          if (d > 0) {
            cur[d][c][b] = cur[d - 1][c][b].subtract(prev[d - 1][c][b].multiply(3)).add(prev2[d - 1][c][b]);
          } else if (c > 0) {
            cur[d][c][b] = cur[d][c - 1][b].subtract(prev[d][c - 1][b].multiply2());
          } else if (b > 0) {
            cur[d][c][b] = cur[d][c][b - 1].subtract(prev[d][c][b - 1]);
          } else {
            cur[d][c][b] = Binomial.binomial(2L * degree, degree);
          }
        }
      }
    }
    mCentral.add(cur);
    if (mBound == 4 && degree >= 3) {
      // With this bound, both queried products have half-degree n.
      mCentral.set(degree - 3, null);
    }
  }

  private Z split(final int[] multiplicities, final boolean reverse) {
    int degree = 0;
    int b = 0;
    int c = 0;
    int d = 0;
    for (int j = 0; j < mSpans.length; ++j) {
      final int count = multiplicities[reverse ? 4 - j : j];
      final int span = mSpans[j];
      degree += count * span;
      if (span == 2) {
        b += count;
      } else if (span == 3) {
        c += count;
      } else if (span == 4) {
        d += count;
      }
    }
    return mCentral.get(degree / 2)[d][c][b];
  }

  @Override
  public Z next() {
    ++mN;
    extend(mN);
    final int[] multiplicities = new int[5];
    Z result = Z.ZERO;
    for (int a = 0; a <= mN; ++a) {
      multiplicities[0] = a;
      final Z chooseA = Binomial.binomial(mN, a);
      for (int b = 0; b <= mN - a; ++b) {
        multiplicities[1] = b;
        final Z chooseB = chooseA.multiply(Binomial.binomial(mN - a, b));
        for (int c = 0; c <= mN - a - b; ++c) {
          final int rest = mN - a - b - c;
          final int e = 2 * mN - b - 2 * c - 3 * rest;
          if (e >= 0 && e <= rest) {
            multiplicities[2] = c;
            multiplicities[3] = rest - e;
            multiplicities[4] = e;
            final Z ways = chooseB.multiply(Binomial.binomial(mN - a - b, c)).multiply(Binomial.binomial(rest, e));
            result = result.add(ways.multiply(split(multiplicities, false)).multiply(split(multiplicities, true)));
          }
        }
      }
    }
    return result;
  }
}
