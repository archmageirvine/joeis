package irvine.oeis.a370;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicIntArray;

/**
 * A370503 a(1) = 1; for n &gt; 1, a(n) is the smallest unused positive number such that sopfr(|a(n) - a(n-1)|) = sopfr(a(n) + a(n-1)) and Omega(|a(n) - a(n-1)|) = Omega(a(n) + a(n-1)), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370503 extends Sequence1 {

  private final DynamicIntArray mSums = new DynamicIntArray();
  private final BitSet mUsed = new BitSet();
  private int mLast = 0;
  private int mLeast = 1;

  private int sum(final int k) {
    if (k > 1 && mSums.get(k) == 0) {
      mSums.set(k, Functions.SOPFR.i(k));
    }
    return mSums.get(k);
  }

  @Override
  public Z next() {
    int k = mLeast;
    while (mLast != 0) {
      final int a = Math.abs(k - mLast);
      final int b = Math.addExact(k, mLast);
      if (sum(a) == sum(b) && Functions.BIG_OMEGA.i(a) == Functions.BIG_OMEGA.i(b)) {
        break;
      }
      k = mUsed.nextClearBit(Math.incrementExact(k));
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mLast = k;
    return Z.valueOf(k);
  }
}
