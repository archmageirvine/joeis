package irvine.oeis.a087;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087618 a(n) is the number of pairs of consecutive numbers (k,k+1) with k&lt;=10^n such that k and k+1 are both squarefree.
 * @author Sean A. Irvine
 */
public class A087618 extends Sequence1 {

  private long mCount = 0;
  private long mLim = 0;
  private long mN = 1;

  @Override
  public Z next() {
    mLim = mLim == 0 ? 1 : mLim * 10;
    while (mN <= mLim) {
      if (Predicates.SQUARE_FREE.is(mN) && Predicates.SQUARE_FREE.is(mN + 1)) {
        ++mCount;
      }
      ++mN;
    }
    return Z.valueOf(mCount);
  }
}
