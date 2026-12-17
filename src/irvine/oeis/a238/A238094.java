package irvine.oeis.a238;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238094 Triangle read by rows: T(n,k) (n &gt;= 1, k &gt;= 0) = number of Dyck paths of semilength k avoiding the pattern U^n D^n.
 * @author Gregory Morse
 */
public class A238094 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  private Z ballot(final int up, final int down) {
    return Binomial.binomial(up + down, down).multiply(up - down + 1).divide(up + 1);
  }

  @Override
  public Z next() {
    if (++mK >= 2 * mN - 1) {
      ++mN;
      mK = 0;
    }
    Z res = ballot(mK, mK);
    // Split at the n-th up-step. The subsequence occurs iff at least n down-steps remain.
    for (int j = 0; j <= mK - mN; ++j) {
      res = res.subtract(ballot(mN - 1, j).multiply(ballot(mK - j, mK - mN)));
    }
    return res;
  }
}
