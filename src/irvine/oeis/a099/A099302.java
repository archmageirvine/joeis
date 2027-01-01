package irvine.oeis.a099;

import java.util.Arrays;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A099302 Number of integer solutions to x' = n, where x' is the arithmetic derivative of x.
 * @author Gregory Morse
 */
public class A099302 extends AbstractSequence {

  private final boolean mOddOnly;
  private final boolean mSemiprimes;
  private long[] mValues = {1, 2};
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param oddOnly restrict the targets to odd numbers
   * @param semiprimes include semiprime solutions
   */
  protected A099302(final int offset, final boolean oddOnly, final boolean semiprimes) {
    super(offset);
    mN = offset;
    mOddOnly = oddOnly;
    mSemiprimes = semiprimes;
  }

  /** Construct the sequence. */
  public A099302() {
    this(2, false, true);
  }

  /**
   * Update the statistic for a derivative.
   * @param previous previous value
   * @param x new solution
   * @return updated value
   */
  protected long update(final long previous, final long x) {
    return previous + 1;
  }

  private void extend() {
    final int low = mValues.length;
    final int high = Math.multiplyExact(low, 2);
    mValues = Arrays.copyOf(mValues, high);
    final Fast primes = new Fast();
    // Write x = m*p with p its largest prime factor. Then x' = m + p*m'.
    for (int m = 2; m < high; ++m) {
      final long d = Functions.ARD.l(m);
      if (d == 1 && (!mSemiprimes || (mOddOnly && m != 2))) {
        continue;
      }
      final long first = Math.max(Functions.GPF.l(m), (low - m + d - 1) / d);
      for (long p = primes.nextPrime(first - 1); p <= (high - 1 - m) / d; p = primes.nextPrime(p)) {
        final int n = (int) (m + p * d);
        if (!mOddOnly || (n & 1) != 0) {
          mValues[n] = update(mValues[n], p * m);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mN == mValues.length) {
      extend();
    }
    return Z.valueOf(mValues[mN++]);
  }
}
