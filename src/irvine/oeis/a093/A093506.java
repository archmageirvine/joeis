package irvine.oeis.a093;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A093506 Variation on Golomb's sequence starting with (1,2): a(n)=length of n-th run of consecutive integers with same parity.
 * @author Gregory Morse
 */
public class A093506 extends Sequence1 {

  private final Queue<Z> mLengths = new ArrayDeque<>();
  private final Z[] mNext = {Z.TWO, Z.ONE};
  private int mParity = 1;
  private long mRemaining = 1;

  @Override
  public Z next() {
    if (mRemaining == 0) {
      mParity ^= 1;
      mRemaining = mLengths.isEmpty() ? 2 : mLengths.remove().longValueExact();
    }
    final Z res = mNext[mParity];
    mNext[mParity] = res.add(2);
    if (res.compareTo(2) > 0) {
      mLengths.add(res);
    }
    --mRemaining;
    return res;
  }
}
