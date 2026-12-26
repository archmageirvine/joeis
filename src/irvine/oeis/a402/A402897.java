package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.util.array.LongDynamicIntArray;

/**
 * A402897 Smallest k such that row k of triangle A402788 contains n.
 * @author Roman Anishchenko
 */
public class A402897 extends A402788 {

  private final LongDynamicIntArray mFirsts = new LongDynamicIntArray();
  private long mN = -1;
  private int mRow = 0;

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      ++mRow;
      for (int k = 0; k < mRow; ++k) {
        final long t = super.next().longValueExact();
        if (mFirsts.get(t) == 0) {
          mFirsts.set(t, mRow);
        }
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}
