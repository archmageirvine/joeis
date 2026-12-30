package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376663 Largest frequency of n in the multiset of multinomial coefficients k!/(x_1! * ... * x_j!) with 1 &lt;= x_1 &lt;= ... &lt;= x_j for a fixed k = x_1 + ... + x_j, i.e., maximum number of times that n appears in a row of A036038.
 * @author Gregory Morse
 */
public class A376663 extends Sequence1 {

  private long mN = 0;
  private final boolean mFirst;

  /**
   * Construct the sequence.
   * @param first return the earliest maximizing row instead of the frequency
   */
  protected A376663(final boolean first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A376663() {
    this(false);
  }

  // Choose the smallest part j; the remaining coefficient must be target / C(n,j).
  static long count(final long n, final long min, final long target) {
    if (target == 1) {
      return 1;
    }
    long ways = 0;
    long choose = 1;
    for (long j = 1; j <= n / 2; ++j) {
      choose = Math.multiplyExact(choose, n - j + 1) / j;
      if (choose > target) {
        break;
      }
      if (j >= min && target % choose == 0) {
        ways += count(n - j, j, target / choose);
      }
    }
    return ways;
  }

  @Override
  public Z next() {
    ++mN;
    long best = 1;
    long first = mN == 1 ? 0 : mN;
    // Apart from 1 and the split (1, k-1), every coefficient is at least C(k,2).
    for (long k = 3; k * (k - 1) / 2 <= mN; ++k) {
      final long ways = count(k, 1, mN);
      if (ways > best || (ways == best && k < first)) {
        best = ways;
        first = k;
      }
    }
    return Z.valueOf(mFirst ? first : best);
  }
}
