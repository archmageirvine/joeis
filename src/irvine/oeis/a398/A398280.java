package irvine.oeis.a398;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A398280 Lexicographically earliest sequence of distinct nonnegative integers such that the absolute difference of two consecutive terms can be computed with carries.
 * @author Gregory Morse
 */
public class A398280 extends Sequence0 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 0;
  private int mPrev = 0;

  private boolean noBorrow(int a, int b) {
    while (b != 0) {
      if (a % 10 < b % 10) {
        return false;
      }
      a /= 10;
      b /= 10;
    }
    return true;
  }

  @Override
  public Z next() {
    int k = mLeast;
    while (!noBorrow(Math.max(k, mPrev), Math.min(k, mPrev))) {
      k = mUsed.nextClearBit(k + 1);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mPrev = k;
    return Z.valueOf(k);
  }
}
