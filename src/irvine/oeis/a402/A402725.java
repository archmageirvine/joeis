package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A402725 a(1) = 1; if a(n) = x has occurred c times in a(1), ..., a(n), then a(n+1) = x+1 if a(c) is the largest term so far, and a(c) otherwise.
 * @author Sean A. Irvine
 */
public class A402725 extends Sequence0 {

  private final DynamicIntArray mA = new DynamicIntArray();
  private final DynamicIntArray mCount = new DynamicIntArray();
  private int mN = -1;
  private int mLength = 1;
  private int mMaximum = 1;

  @Override
  public Z next() {
    if (++mN == 0) {
      mA.set(0, 1);
      mCount.set(1, 1);
      return Z.ONE;
    }
    final int x = mA.get(mN - 1);
    final int t = mA.get(mCount.get(x) - 1);
    final int y = t == mMaximum ? x + 1 : t;
    mA.set(mN, y);
    if (y >= mLength) {
      mLength = y + 1;
    }
    mCount.increment(y);
    mMaximum = Math.max(mMaximum, y);
    return Z.valueOf(y);
  }
}
