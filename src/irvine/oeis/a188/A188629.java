package irvine.oeis.a188;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A188629 Numbers k such that k^2 has one more divisor than k^2 - 1.
 * @author Gregory Morse
 */
public class A188629 extends Sequence1 {

  private static final int BLOCK_SIZE = 1 << 16;
  private final SegmentedMultiplicativeSieve mCounts = new SegmentedMultiplicativeSieve(BLOCK_SIZE + 2, (p, e) -> e + 1);
  private final SegmentedMultiplicativeSieve mSquareCounts = new SegmentedMultiplicativeSieve(BLOCK_SIZE, (p, e) -> 2 * e + 1);
  private long mStart = 2 - BLOCK_SIZE;
  private int mIndex = BLOCK_SIZE;

  @Override
  public Z next() {
    while (true) {
      if (mIndex == BLOCK_SIZE) {
        mStart = Math.addExact(mStart, BLOCK_SIZE);
        mCounts.sieve(mStart - 1, 1);
        mSquareCounts.sieve(mStart, 1);
        mIndex = 0;
      }
      final int k = mIndex++;
      final long n = mStart + k;
      long d = mCounts.value(k) * mCounts.value(k + 2);
      if ((n & 1) != 0) {
        // One of n-1 and n+1 has one factor 2; let e be the other's 2-adic valuation.
        final int e = Math.max(Long.numberOfTrailingZeros(n - 1), Long.numberOfTrailingZeros(n + 1));
        d = d / (2 * (e + 1)) * (e + 2);
      }
      if (mSquareCounts.value(k) == d + 1) {
        return Z.valueOf(n);
      }
    }
  }

  /** Construct the sequence. */
  public A188629() {
    super();
  }
}
