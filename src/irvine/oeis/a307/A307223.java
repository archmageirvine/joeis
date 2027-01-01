package irvine.oeis.a307;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307223 Irregular table T(n, k) read by rows: n-th row gives number of subsets of the divisors of n which sum to k for 1 &lt;= k &lt;= sigma(n).
 * @author Gregory Morse
 */
public class A307223 extends Sequence1 {

  private long mN = 0;
  private Z[] mRow = {};
  private int mK = 0;

  /**
   * Counts of subsets of the divisors of n by sum, including the empty subset.
   * @param n number to factor
   * @return counts indexed by sum
   */
  public static Z[] counts(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] counts = new Z[fs.sigma().intValueExact() + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    int sum = 0;
    for (final Z d : fs.divisorsSorted()) {
      final int v = d.intValueExact();
      for (int k = sum; k >= 0; --k) {
        counts[k + v] = counts[k + v].add(counts[k]);
      }
      sum += v;
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mK >= mRow.length) {
      mRow = counts(++mN);
      mK = 1;
    }
    return mRow[mK];
  }
}
