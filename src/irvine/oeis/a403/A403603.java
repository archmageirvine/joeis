package irvine.oeis.a403;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicLongArray;

/**
 * A403603 a(1) = a(2) = 1; for n &gt; 2, a(n) is the smallest positive integer not yet appearing in the triangle that has a(1), ..., a(n-1) as its first row and, in each further row, the sums of adjacent terms of the row above.
 * @author Sean A. Irvine
 */
public class A403603 extends Sequence0 {

  private final HashSet<Long> mForbidden = new HashSet<>();
  private long mLeastUnused = 0;
  private final LongDynamicLongArray mA = new LongDynamicLongArray();

  @Override
  public Z next() {
    if (mLeastUnused == 0) {
      mLeastUnused = 1;
      mA.set(0, 1L);
      return Z.ONE;
    }
    while (mForbidden.remove(mLeastUnused)) {
      ++mLeastUnused;
    }
    mForbidden.add(mLeastUnused);
    long t = mLeastUnused;
    final long end = mA.length();
    for (long k = 0; k <= end; ++k) {
      final long v = t;
      t += mA.get(k);
      mForbidden.add(t);
      mA.set(k, v);
    }
    return Z.valueOf(mLeastUnused);
  }
}
