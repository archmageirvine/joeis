package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;
import irvine.util.array.DynamicArray;

/**
 * A030067 The "Semi-Fibonacci sequence": a(1) = 1; a(n) = a(n/2) (n even); a(n) = a(n-1) + a(n-2) (n odd).
 * @author Sean A. Irvine
 */
public class A030067 extends Sequence1 implements DirectSequence {

  private final DynamicArray<Z> mOdd = new DynamicArray<>();
  private long mN = 0;

  @Override
  public Z a(final long n) {
    if (n < 1) {
      throw new IllegalArgumentException();
    }
    // Even indices reduce to their odd part. Store only a(2k+1).
    final int k = Math.toIntExact(n >>> (Long.numberOfTrailingZeros(n) + 1));
    while (mOdd.length() <= k) {
      final int j = mOdd.length();
      mOdd.set(j, j == 0 ? Z.ONE : mOdd.get(j - 1).add(mOdd.get(j >>> (Integer.numberOfTrailingZeros(j) + 1))));
    }
    return mOdd.get(k);
  }

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
