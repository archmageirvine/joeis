package irvine.oeis.a217;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A217489 Least positive integer without a digit 1, not listed earlier and not divisible by any digit of the preceding term.
 * @author Gregory Morse
 */
public class A217489 extends Sequence1 {

  private final int[] mLeast = new int[1 << 10];
  private final BitSet mUsed = new BitSet();
  private int mLast = 0;

  private boolean divisible(final int k) {
    for (int j = mLast; j != 0; j /= 10) {
      final int d = j % 10;
      if (d != 0 && k % d == 0) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z next() {
    final int mask = Functions.SYNDROME.i(mLast);
    int k = mUsed.nextClearBit(Math.max(2, mLeast[mask]));
    while (String.valueOf(k).indexOf('1') >= 0 || divisible(k)) {
      k = mUsed.nextClearBit(k + 1);
    }
    mLeast[mask] = k + 1;
    mUsed.set(k);
    mLast = k;
    return Z.valueOf(k);
  }
}
