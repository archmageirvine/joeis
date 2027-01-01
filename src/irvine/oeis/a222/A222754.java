package irvine.oeis.a222;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A222754 Least odd number k such that difference between halving and tripling steps in Collatz (3x+1) trajectory of k is n, or 0 if there is no such k.
 * @author Gregory Morse
 */
public class A222754 extends Sequence0 {

  private final Map<Integer, Z> mFirst = new HashMap<>();
  private Z mK = Z.NEG_ONE;
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Inverting the last odd step gives no odd starts at 1, 2 or 4.
    // For odd n >= 3 invert from 1, and for even n >= 6 invert from 13.
    if (mN < 5) {
      final List<Z> row = new ArrayList<>();
      A222752.oddStarts(row, mN);
      return row.isEmpty() ? Z.ZERO : Collections.min(row);
    }
    while (!mFirst.containsKey(mN)) {
      mK = mK.add(2);
      Z x = mK;
      int diff = 0;
      while (!x.isOne()) {
        x = Functions.COLLATZ.z(x);
        final int h = x.getLowestSetBit();
        diff += h - 1;
        x = x.shiftRight(h);
      }
      if (diff >= mN) {
        mFirst.putIfAbsent(diff, mK);
      }
    }
    return mFirst.remove(mN);
  }
}
