package irvine.oeis.a197;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicIntArray;

/**
 * A197877 Smallest number m such that A096535(m) = n.
 * @author Gregory Morse
 */
public class A197877 extends Sequence0 {

  private final DynamicIntArray mFirst = new DynamicIntArray();
  private int mN = -1;
  private int mK = 1;
  private int mA = 1;
  private int mB = 1;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.ZERO;
    }
    while (mFirst.get(mN) == 0) {
      mK = Math.incrementExact(mK);
      final int t = (int) (((long) mA + mB) % mK);
      mA = mB;
      mB = t;
      if (mFirst.get(t) == 0) {
        mFirst.set(t, mK);
      }
    }
    return Z.valueOf(mFirst.get(mN));
  }
}
