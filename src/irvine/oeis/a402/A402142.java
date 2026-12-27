package irvine.oeis.a402;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CompositionGrowthCounts;
import irvine.oeis.Sequence0;

/**
 * A402142 Regular triangle read by rows where T(n,k) is the number of k-part integer compositions of n that do not comprise a 1-based restricted growth sequence.
 * @author Gregory Morse
 */
public class A402142 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;
  private Z[] mGrowth;

  @Override
  public Z next() {
    if (++mK > mN) {
      mGrowth = CompositionGrowthCounts.growthRow(++mN);
      mK = 0;
    }
    final Z all = mN == 0 ? Z.ONE : Binomial.binomial(mN - 1, mK - 1);
    return all.subtract(mGrowth[mK]);
  }
}
