package irvine.oeis.a387;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A387094 An infinite variant of the EKG sequence (A064413) such that for any n &gt; 0, a(2*n) &gt; a(2*n-1) and a(2*n) &gt; a(2*n+1).
 * @author Gregory Morse
 */
public class A387094 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLast = 0;
  private int mPending = 0;

  @Override
  public Z next() {
    if (mLast == 0) {
      mLast = 1;
    } else if (mPending != 0) {
      mLast = mPending;
      mPending = 0;
    } else {
      // Choose the least possible peak that also permits a following valley.
      for (int k = mUsed.nextClearBit(mLast + 1); mPending == 0; k = mUsed.nextClearBit(k + 1)) {
        if (mLast == 1 || Functions.GCD.i(k, mLast) > 1) {
          for (int j = mUsed.nextClearBit(2); j < k; j = mUsed.nextClearBit(j + 1)) {
            if (Functions.GCD.i(k, j) > 1) {
              mLast = k;
              mPending = j;
              break;
            }
          }
        }
      }
    }
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
