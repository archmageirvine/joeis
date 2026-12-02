package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A400023 allocated for Alper Ferudun.
 * @author Sean A. Irvine
 */
public class A400023 extends Sequence1 {

  // After Alper Ferudun

  private final LongDynamicLongArray mBowls = new LongDynamicLongArray();
  private long mN = 0;

  @Override
  public Z next() {
    ++mN;
    long k = 0;
    while (k < mBowls.length() && mBowls.get(k) == 0) {
      ++k;
    }
    if (k == mBowls.length()) {
      mBowls.set(k, 1L);
    }
    mBowls.add(k, -1);
    for (int j = 0; j < k; ++j) {
      mBowls.set(j, mN - 1);
    }
    return Z.valueOf(k + 1);
  }
}
