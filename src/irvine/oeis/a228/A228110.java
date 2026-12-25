package irvine.oeis.a228;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a220.A220517;

/**
 * A228110 Height after n-th step of the infinite Dyck path in which the k-th ascending line segment has A141285(k) steps and the k-th descending line segment has A194446(k) steps, n &gt;= 0, k &gt;= 1.
 * @author Gregory Morse
 */
public class A228110 extends Sequence0 {

  private final A220517 mRuns = new A220517();
  private boolean mFirst = true;
  private int mDirection = -1;
  private Z mRemaining = Z.ZERO;
  private Z mHeight = Z.ZERO;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    if (mRemaining.isZero()) {
      mRemaining = mRuns.next();
      mDirection = -mDirection;
    }
    mRemaining = mRemaining.subtract(1);
    mHeight = mHeight.add(mDirection);
    return mHeight;
  }
}
