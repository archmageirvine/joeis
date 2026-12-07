package irvine.oeis.a126;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A126013 Inverse of the injection A126011, with zero elsewhere.
 * @author Gregory Morse
 */
public class A126013 extends Sequence0 {

  private final A126011 mGames = new A126011();
  private Z mCode = mGames.next();
  private Z mRank = Z.ZERO;
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    if (!mN.equals(mCode)) {
      return Z.ZERO;
    }
    final Z rank = mRank;
    mRank = mRank.add(1);
    mCode = mGames.next();
    return rank;
  }
}
