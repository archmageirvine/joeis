package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a005.A005185;
import irvine.oeis.a076.A076701;
import irvine.util.array.LongDynamicLongArray;

/**
 * A087753 a(n) = least k such that A005185(k)=n; or 0 if there is no such k.
 * @author Sean A. Irvine
 */
public class A087753 extends Sequence1 {

  private final Sequence mQ = new A005185();
  private final Sequence mZeros = new A076701();
  private final LongDynamicLongArray mFirsts = new LongDynamicLongArray();
  private long mZ = mZeros.next().longValueExact();
  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mN == mZ) {
      mZ = mZeros.next().longValueExact();
      return Z.ZERO;
    }
    while (mFirsts.get(mN) == 0) {
      ++mK;
      final long t = mQ.next().longValueExact();
      if (mFirsts.get(t) == 0) {
        mFirsts.set(t, mK);
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}

