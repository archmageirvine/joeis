package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicLongArray;

/**
 * A376076 A variant of the inventory sequence which only counts prime numbers and only allows the values in the sequence to be 0, 1, or a prime number.
 * @author Gregory Morse
 */
public class A376076 extends Sequence1 {

  private final DynamicLongArray mCounts = new DynamicLongArray();
  private int mPrime = 2;
  private int mMax = 2;

  @Override
  public Z next() {
    if (mCounts.get(2) < 2) {
      mCounts.increment(2);
      return Z.TWO;
    }
    final long count = mCounts.get(mPrime);
    final int t = Math.toIntExact(count < 2 ? count : Functions.PREV_PRIME.l(count + 1));
    mCounts.increment(t);
    mMax = Math.max(mMax, t);
    mPrime = mPrime >= mMax ? 2 : Functions.NEXT_PRIME.i(mPrime);
    return Z.valueOf(t);
  }
}
