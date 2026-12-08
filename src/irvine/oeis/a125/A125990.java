package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a126.A126011;

/**
 * A125990 Number of partisan games for which A106486-encoding of the minimal representation is less than 2^n.
 * @author Gregory Morse
 */
public class A125990 extends Sequence0 {

  private final A126011 mGames = new A126011();
  private Z mGame = mGames.next();
  private Z mBound = Z.ONE;
  private Z mCount = Z.ZERO;

  @Override
  public Z next() {
    while (mGame.compareTo(mBound) < 0) {
      mGame = mGames.next();
      mCount = mCount.add(1);
    }
    mBound = mBound.multiply2();
    return mCount;
  }
}
