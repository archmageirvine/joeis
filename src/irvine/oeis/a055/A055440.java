package irvine.oeis.a055;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A055440 Distribution of first digit of mantissa following Benford's law, using d'Hondt method.
 * @author Gregory Morse
 */
public class A055440 extends Sequence1 {

  private final CR[] mWeights = new CR[10];
  private final long[] mCounts = new long[10];
  private long mN = 0;

  /** Construct the sequence. */
  public A055440() {
    for (int d = 1; d <= 9; ++d) {
      mWeights[d] = CR.valueOf(new Q(d + 1, d)).log().divide(CR.LOG10);
    }
  }

  /**
   * Priority for the next allocation.
   * @param n number of seats including this one
   * @param p Benford probability of the digit
   * @param count previous allocations to the digit
   * @return priority
   */
  protected CR priority(final long n, final CR p, final long count) {
    return p.divide(count + 1);
  }

  @Override
  public Z next() {
    ++mN;
    int best = 1;
    CR max = priority(mN, mWeights[1], mCounts[1]);
    for (int d = 2; d <= 9; ++d) {
      final CR score = priority(mN, mWeights[d], mCounts[d]);
      if (score.compareTo(max) > 0) {
        max = score;
        best = d;
      }
    }
    ++mCounts[best];
    return Z.valueOf(best);
  }
}
