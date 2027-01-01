package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.LongDynamicBooleanArray;

/**
 * A249603 A084937 mod 3.
 * @author Gregory Morse
 */
public class A249603 extends Sequence1 {

  private final LongDynamicBooleanArray mUsed = new LongDynamicBooleanArray();
  private final long[] mFirst = {6, 1, 2, 3, 4, 5};
  private long mA = 1;
  private long mB = 1;

  @Override
  public Z next() {
    // Separate the residue classes so an even predecessor skips all unused evens.
    long best = Long.MAX_VALUE;
    for (int r = 0; r < mFirst.length; ++r) {
      if (((r & 1) != 0 || (mA & mB & 1) != 0) && (r % 3 != 0 || (mA % 3 != 0 && mB % 3 != 0))) {
        while (mUsed.isSet(mFirst[r])) {
          mFirst[r] += mFirst.length;
        }
        for (long k = mFirst[r]; k < best; k += mFirst.length) {
          if (!mUsed.isSet(k) && Functions.GCD.l(k, mA) == 1 && Functions.GCD.l(k, mB) == 1) {
            best = k;
          }
        }
      }
    }
    mUsed.set(best);
    mA = mB;
    mB = best;
    return Z.valueOf(best % 3);
  }
}
