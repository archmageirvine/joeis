package irvine.oeis.a257;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A257277 a(n+1) has a digit that divides a(n) and is the least positive integer not appearing earlier with this property.
 * @author Gregory Morse
 */
public class A257277 extends Sequence0 {

  private final BitSet mUsed = new BitSet();
  private int mLast = -1;
  private int mLeast = 1;

  private boolean accept(final int k) {
    for (int j = k; j > 0; j /= 10) {
      final int d = j % 10;
      if (d != 0 && mLast % d == 0) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    if (mLast == -1) {
      mLast = 0;
      return Z.ZERO;
    }
    int k = mLeast;
    while (!accept(k)) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mLast = k;
    return Z.valueOf(k);
  }
}
