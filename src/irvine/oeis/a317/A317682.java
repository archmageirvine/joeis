package irvine.oeis.a317;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A317682 Number of partitions of n into a prime and two distinct squares.
 * @author Gregory Morse
 */
public class A317682 extends Sequence0 {

  private final int mMin;
  private final boolean mDistinct;
  private long[] mCounts = new long[0];
  private int mN = -1;

  protected A317682(final int min, final boolean distinct) {
    mMin = min;
    mDistinct = distinct;
  }

  /** Construct the sequence. */
  public A317682() {
    this(0, true);
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN + 16;
      mCounts = new long[size];
      final int[] pairs = new int[size];
      for (long j = mMin; j * j < size; ++j) {
        for (long k = mDistinct ? j + 1 : j; j * j + k * k < size; ++k) {
          ++pairs[(int) (j * j + k * k)];
        }
      }
      final Fast primes = new Fast();
      for (long p = 2; p < size; p = primes.nextPrime(p)) {
        for (int j = (int) p; j < size; ++j) {
          mCounts[j] += pairs[j - (int) p];
        }
      }
    }
    return Z.valueOf(mCounts[mN]);
  }
}
