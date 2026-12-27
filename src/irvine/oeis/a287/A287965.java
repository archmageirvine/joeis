package irvine.oeis.a287;

import java.util.function.IntPredicate;
import java.util.function.LongUnaryOperator;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A287965 Smallest number which can be represented as the sum of distinct squares of primes in exactly n ways, or 0 if no such integer exists.
 * @author Gregory Morse
 */
public class A287965 extends Sequence1 {

  private final LongUnaryOperator mPart;
  private final IntPredicate mAccept;
  private final int mStart;
  private int[] mFirst = new int[1];
  private int mN = 0;
  private int mLimit = 1024;

  // Nagura gives a prime below 6p/5 after each prime p >= 25.
  // From start onwards consecutive part sizes must have ratio at most 2.
  protected A287965(final LongUnaryOperator part, final IntPredicate accept, final int start) {
    mPart = part;
    mAccept = accept;
    mStart = start;
  }

  /** Construct the sequence. */
  public A287965() {
    this(k -> Functions.PRIME.z(k).square().longValueExact(), k -> true, 10);
  }

  private void compute(final int bound) {
    while (true) {
      final int[] counts = new int[mLimit];
      counts[0] = 1;
      boolean covered = false;
      for (int k = 1; ; ++k) {
        final long part = mPart.applyAsLong(k);
        if (part >= mLimit) {
          break;
        }
        final int p = (int) part;
        for (int j = mLimit - 1; j >= p; --j) {
          counts[j] = (int) Math.min(bound + 1L, (long) counts[j] + counts[j - p]);
        }
        // If a terminal interval of length 2p exceeds the bound, the next
        // part q <= 2p extends it by q, giving length at least 2q. Thus
        // all later sums exceed the bound, including those outside the array.
        if (!covered && k >= mStart && 2L * p < mLimit) {
          covered = true;
          for (int j = mLimit - 2 * p; j < mLimit; ++j) {
            if (counts[j] <= bound) {
              covered = false;
              break;
            }
          }
        }
      }
      if (covered) {
        mFirst = new int[bound + 1];
        for (int j = 1; j < mLimit; ++j) {
          final int count = counts[j];
          if (count > 0 && count <= bound && mFirst[count] == 0 && mAccept.test(j)) {
            mFirst[count] = j;
          }
        }
        return;
      }
      mLimit = Math.multiplyExact(mLimit, 2);
    }
  }

  @Override
  public Z next() {
    if (++mN == mFirst.length) {
      compute(Math.multiplyExact(mN, 2));
    }
    return Z.valueOf(mFirst[mN]);
  }
}
