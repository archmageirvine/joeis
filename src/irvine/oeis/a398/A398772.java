package irvine.oeis.a398;

import java.util.Collections;
import java.util.List;

import irvine.math.ContinuedFractionUtils;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A398772 Irregular triangle read by rows: row 1 is the continued fraction of g(1) = 0, and row n &gt; 1 is that of the (n-1)-th record low over x &gt; 1 of g(x) = (x - y)/x, where y is the first value after x in the trajectory of x under T(x) = x/2 (x even), (3x+1)/2 (x odd) that is below x or equal to 1.
 * @author Sean A. Irvine
 */
public class A398772 extends Sequence1 {

  private Q mRecordLow = Q.TWO;
  private long mK = 1;
  private List<Z> mCf = Collections.singletonList(Z.ZERO);
  private int mM = -1;

  private void updateRecordLow() {
    while (true) {
      final Z start = Z.valueOf(++mK);
      Z x = start;
      do {
        x = x.isEven() ? x.divide2() : x.multiply(3).add(1).divide2();
      } while (x.compareTo(start) >= 0);
      final Q g = new Q(start.subtract(x), start);
      if (g.compareTo(mRecordLow) < 0) {
        mRecordLow = g;
        return;
      }
    }
  }

  @Override
  public Z next() {
    if (++mM >= mCf.size()) {
      updateRecordLow();
      mCf = ContinuedFractionUtils.continuedFraction(mRecordLow);
      mM = 0;
    }
    return mCf.get(mM);
  }
}
