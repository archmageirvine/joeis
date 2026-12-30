package irvine.oeis.a277;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A277816 a(n) = the least k &gt; n for which A264977(k) = A264977(n), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A277816 extends Sequence0 {

  private final A277815 mPrevious = new A277815();
  private final Map<Z, Z> mNext = new HashMap<>();
  private long mN = -1;
  private long mIndex = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final Z n = Z.valueOf(mN);
    while (!mNext.containsKey(n)) {
      final Z prev = mPrevious.next();
      ++mIndex;
      if (!prev.isZero()) {
        mNext.put(prev, Z.valueOf(mIndex));
      }
    }
    return mNext.remove(n);
  }
}
