package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a064.A064800;

/**
 * A319504 Indices of valleys (i.e. local minima) in A064800.
 * @author Gregory Morse
 */
public class A319504 extends Sequence1 {

  private final A064800 mSeq = new A064800();
  private long mN = 0;
  private Z mLast;
  private boolean mFalling;

  @Override
  public Z next() {
    if (mLast == null) {
      mLast = mSeq.next();
    }
    while (true) {
      ++mN;
      final Z t = mSeq.next();
      final int c = t.compareTo(mLast);
      mLast = t;
      final boolean valley = mFalling && c > 0;
      mFalling = c < 0;
      if (valley) {
        return Z.valueOf(mN);
      }
    }
  }
}
