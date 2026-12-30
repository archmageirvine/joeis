package irvine.oeis.a337;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337687 a(1) = 2; for n &gt; 1, a(n) = smallest number not occurring earlier which shares a prime factor with a(n-1) and also has a prime factor which is not a factor of a(n-1).
 * @author Gregory Morse
 */
public class A337687 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLast = 1;

  @Override
  public Z next() {
    if (mLast == 1) {
      mLast = 2;
    } else {
      for (int k = mUsed.nextClearBit(3); ; k = mUsed.nextClearBit(k + 1)) {
        final int g = Functions.GCD.i(k, mLast);
        if (g > 1 && Functions.RAD.i(k) != Functions.RAD.i(g)) {
          mLast = k;
          break;
        }
      }
    }
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
