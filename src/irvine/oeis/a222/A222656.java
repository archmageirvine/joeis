package irvine.oeis.a222;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;
import java.util.Arrays;

/**
 * A222656 Number T(n,k) of partitions of n using exactly k primes; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=floor(n/2), read by rows.
 * @author Gregory Morse
 */
public class A222656 extends BaseTriangle {
  private final Fast mPrime = new Fast();
  private final int mStride;
  private Z[][] mCounts = {};

  /** Construct the sequence. */
  public A222656() {
    this(1);
  }

  /**
   * Choose the stride between successive partition totals.
   * @param stride row stride
   */
  protected A222656(final int stride) {
    super(0, 0, 0, n -> stride * n / 2 + 1);
    mStride = stride;
  }

  private void extend(final int limit) {
    final Z[][] counts = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      counts[n] = new Z[n / 2 + 1];
      Arrays.fill(counts[n], Z.ZERO);
    }
    counts[0][0] = Z.ONE;
    for (int part = 1; part <= limit; ++part) {
      final int shift = mPrime.isPrime(part) ? 1 : 0;
      for (int n = part; n <= limit; ++n) {
        final Z[] from = counts[n - part];
        for (int k = 0; k < from.length; ++k) {
          counts[n][k + shift] = counts[n][k + shift].add(from[k]);
        }
      }
    }
    mCounts = counts;
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    final int total = mStride * n;
    if (total >= mCounts.length) {
      extend(2 * total);
    }
    return k > total / 2 ? Z.ZERO : mCounts[total][k];
  }
}
