package irvine.oeis.a002;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A002762 Number of bipartite partitions.
 * @author Sean A. Irvine
 */
public class A002762 extends AbstractSequence {

  /**
   * Constructor with offset.
   * @param offset first index
   */
  protected A002762(final int offset) {
    super(offset);
  }

  /** Construct the sequence. */
  public A002762() {
    super(0);
  }

  private final int mM = m();
  private final int mK = k();
  private int mN = -1;

  protected int m() {
    return 6;
  }

  protected int k() {
    return 2;
  }

  private Z[] mCounts = new Z[0];

  private Z[] counts(final int n) {
    final Z[][] dp = new Z[mM + 1][n + 1];
    for (final Z[] row : dp) {
      Arrays.fill(row, Z.ZERO);
    }
    dp[0][0] = Z.ONE;
    // Unbounded parts (r,t) with t = 0 or k <= t <= m, excluding (0,0).
    for (int t = 0; t <= mM; ++t) {
      if (t == 0 || t >= mK) {
        for (int r = t == 0 ? 1 : 0; r <= n; ++r) {
          for (int j = t; j <= mM; ++j) {
            for (int i = r; i <= n; ++i) {
              dp[j][i] = dp[j][i].add(dp[j - t][i - r]);
            }
          }
        }
      }
    }
    return dp[mM];
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      mCounts = counts(Math.max(8, 2 * mN));
    }
    return mCounts[mN];
  }
}
