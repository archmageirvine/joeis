package irvine.oeis.a106;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000081;

/**
 * A106236 Triangle of the numbers of different forests with m rooted trees having distinct orders.
 * @author Gregory Morse
 */
public class A106236 extends Sequence1 {

  private final Sequence mTrees;
  private final List<Z> mCounts = new ArrayList<>();
  private Z[] mRow;
  private int mN = 0;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param trees tree counts starting at order zero
   */
  protected A106236(final Sequence trees) {
    mTrees = trees;
    mTrees.next();
  }

  /** Construct the sequence. */
  public A106236() {
    this(new A000081());
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 1;
      ++mN;
      mCounts.add(mTrees.next());
      // Coefficients of the product of 1 + trees(j) * y * x^j.
      final Z[][] dp = new Z[mN + 1][mN + 1];
      dp[0][0] = Z.ONE;
      for (int j = 1; j <= mN; ++j) {
        for (int n = mN; n >= j; --n) {
          for (int k = 0; k < j && k * (k + 1) / 2 <= n - j; ++k) {
            if (dp[n - j][k] != null) {
              final Z count = dp[n - j][k].multiply(mCounts.get(j - 1));
              dp[n][k + 1] = dp[n][k + 1] == null ? count : dp[n][k + 1].add(count);
            }
          }
        }
      }
      mRow = dp[mN];
    }
    return mRow[mK] == null ? Z.ZERO : mRow[mK];
  }
}
