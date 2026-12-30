package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337580 a(n) is the sequence of turns in the n-th iteration of the dragon curve encoded in binary (L=1, R=0) represented in decimal.
 * @author Gregory Morse
 */
public class A337580 extends Sequence1 {

  private Z mTurns = Z.ZERO;
  private Z mReflected = Z.ZERO;
  private int mLength = 0;

  @Override
  public Z next() {
    // Both words have the same two halves and differ only at the central turn.
    mReflected = mTurns.shiftLeft(mLength + 1).add(mReflected);
    mTurns = mReflected.setBit(mLength);
    mLength = 2 * mLength + 1;
    return mTurns;
  }
}
