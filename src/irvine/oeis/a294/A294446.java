package irvine.oeis.a294;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002487;

/**
 * A294446 The tree of Farey fractions (or the Stern-Brocot tree), read across rows (the fraction i/j is represented as the pair i,j).
 * @author Gregory Morse
 */
public class A294446 extends Sequence0 {

  private final A002487 mStern = new A002487();
  private long mSize = 2;
  private long mK = 0;
  private boolean mDen = false;

  @Override
  public Z next() {
    mDen = !mDen;
    if (mDen) {
      return mStern.a(mK);
    }
    final Z res = mStern.a(mSize + mK);
    if (++mK > mSize) {
      mSize *= 2;
      mK = 0;
    }
    return res;
  }
}
