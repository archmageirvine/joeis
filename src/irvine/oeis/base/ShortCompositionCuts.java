package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts compositions with cuts-resistance at most or exactly two.
 * @author Gregory Morse
 */
public class ShortCompositionCuts extends Sequence0 {

  private final boolean mExactlyTwo;
  private final List<Z[][]> mMemo = new ArrayList<>();
  private final List<Z> mSingle = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param exactlyTwo require two rather than at most two cuts
   */
  protected ShortCompositionCuts(final boolean exactlyTwo) {
    mExactlyTwo = exactlyTwo;
  }

  private Z count(final int n, final int last, final int doubled) {
    if (n == 0) {
      return Z.ONE;
    }
    final int r = last <= n ? last : 0;
    final int d = doubled <= n / 2 ? doubled : 0;
    final Z[][] memo = mMemo.get(n);
    if (memo[r][d] == null) {
      Z total = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        if (k != r) {
          total = total.add(count(n - k, k, d));
          // A doubled run survives one cut. These survivors must alternate
          // between distinct values even when single runs lie between them.
          if (2 * k <= n && k != d) {
            total = total.add(count(n - 2 * k, k, k));
          }
        }
      }
      memo[r][d] = total;
    }
    return memo[r][d];
  }

  @Override
  public Z next() {
    final int n = ++mN;
    mMemo.add(new Z[n + 1][n / 2 + 1]);
    final Z all = count(n, 0, 0);
    if (!mExactlyTwo) {
      return all;
    }
    Z carlitz = n == 0 ? Z.ONE : Z.ZERO;
    for (int k = 1; k <= n; ++k) {
      // Coefficients of x^k/(1+x^k) alternate at multiples of k.
      boolean add = true;
      for (int j = k; j <= n; j += k) {
        final Z term = mSingle.get(n - j);
        carlitz = add ? carlitz.add(term) : carlitz.subtract(term);
        add = !add;
      }
    }
    mSingle.add(carlitz);
    return all.subtract(carlitz);
  }
}
