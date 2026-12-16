package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A402987 allocated for Yong Kong.
 * @author Sean A. Irvine
 */
public class A402987 extends Sequence0 {

  private final DynamicIntArray mFirsts = new DynamicIntArray();
  private final Sequence mS = new A402788();
  private int mN = -1;
  private int mM = 0;

  @Override
  public Z next() {
    ++mN;
    while (mFirsts.get(mN) == 0) {
      ++mM;
      for (long k = 0; k < mM; ++k) {
        final int h = mS.next().intValueExact();
        if (mFirsts.get(h) == 0) {
          mFirsts.set(h, mM);
        }
      }
    }
    return Z.valueOf(mFirsts.get(mN));
  }
}
