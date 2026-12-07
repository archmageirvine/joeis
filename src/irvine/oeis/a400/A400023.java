package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicLongArray;

/**
 * A400023 a(n) is the number of the bowl from which a stone is taken at step n, where bowls numbered 1, 2, 3, ... start with one stone each and, at step n, one stone is taken from the first nonempty bowl and n-1 stones are put into each bowl before it.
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
