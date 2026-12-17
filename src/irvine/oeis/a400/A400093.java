package irvine.oeis.a400;

import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A400093 a(n) = n for 1 &lt;= n &lt;= 3. For n &gt;= 4, a(n) is the number of subsets S of {1, ..., n-1} for which the sum of a(k) over k in S equals n.
 * @author Sean A. Irvine
 */
public class A400093 extends Sequence1 {

  private final ArrayList<Z> mA = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    final Z t;
    if (++mN <= 3) {
      t = Z.valueOf(mN);
    } else {
      // Compute the number of subsets of previous terms having sum mN.
      final Z[] dp = new Z[mN + 1];
      Arrays.fill(dp, Z.ZERO);
      dp[0] = Z.ONE;
      for (final Z a : mA) {
        if (a.compareTo(Z.valueOf(mN)) <= 0) {
          final int v = a.intValueExact();
          for (int k = mN; k >= v; --k) {
            dp[k] = dp[k].add(dp[k - v]);
          }
        }
      }
      t = dp[mN];
    }
    mA.add(t);
    return t;
  }
}
