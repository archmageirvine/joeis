package irvine.oeis.a263;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a002.A002182;

/**
 * A263087 a(n) = A060990(n^2); number of solutions to x - d(x) = n^2, where d(x) is the number of divisors of x (A000005).
 * @author Gregory Morse
 */
public class A263087 extends Sequence0 {

  private final A002182 mRecords = new A002182();
  private Z mNext = mRecords.next();
  private int mBound;
  private SegmentedMultiplicativeSieve mSieve;
  private long mN = -1;

  @Override
  public Z next() {
    ++mN;
    final long square = Math.multiplyExact(mN, mN);
    // x - n^2 = d(x) <= 2 sqrt(x), so x <= n^2 + 2n + 4.
    // Only search up to the largest divisor count in this range.
    final long end = Math.addExact(square, 2 * mN + 4);
    while (mNext.compareTo(end) <= 0) {
      mBound = Functions.SIGMA0.i(mNext);
      mNext = mRecords.next();
      mSieve = new SegmentedMultiplicativeSieve(mBound, (p, e) -> e + 1);
    }
    mSieve.sieve(square + 1, 1);
    int count = 0;
    for (int d = 1; d <= mBound; ++d) {
      if (mSieve.value(d - 1) == d) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
