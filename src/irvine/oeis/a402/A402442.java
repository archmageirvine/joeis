package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicByteArray;

/**
 * A402442 a(1) = 1. For k = 1, 2, 3, ..., append a copy of the first a(k) terms of the sequence with the last term of the copy increased by 1.
 * @author Sean A. Irvine
 */
public class A402442 extends Sequence1 {

  private final LongDynamicByteArray mA = new LongDynamicByteArray();
  {
    mA.set(0, (byte) 1);
  }
  private long mN = -1;
  private long mM = -1;

  @Override
  public Z next() {
    if (++mN >= mA.length()) {
      ++mM;
      for (long k = 0; k < mA.get(mM); ++k) {
        mA.set(mA.length(), mA.get(k));
      }
      mA.increment(mA.length() - 1);
    }
    return Z.valueOf(mA.get(mN));
  }
}
