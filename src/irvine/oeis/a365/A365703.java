package irvine.oeis.a365;

import java.util.BitSet;
import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A365703 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared whose string value contains at least one prime factor of a(n-1).
 * @author Gregory Morse
 */
public class A365703 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private final HashMap<Integer, Integer> mLeast = new HashMap<>();
  private int mLast = 0;

  @Override
  public Z next() {
    if (mLast < 2) {
      ++mLast;
    } else {
      int best = Integer.MAX_VALUE;
      for (final Z p : Jaguar.factor(mLast).toZArray()) {
        final String s = p.toString();
        final int q = p.intValue();
        int k = mUsed.nextClearBit(mLeast.getOrDefault(q, q));
        while (!String.valueOf(k).contains(s)) {
          k = mUsed.nextClearBit(k + 1);
        }
        mLeast.put(q, k);
        best = Math.min(best, k);
      }
      mLast = best;
    }
    mUsed.set(mLast);
    return Z.valueOf(mLast);
  }
}
