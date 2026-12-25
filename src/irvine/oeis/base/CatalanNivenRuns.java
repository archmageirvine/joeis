package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a014.A014420;

/**
 * Runs of integers divisible by the size of their greedy Catalan representation.
 * @author Gregory Morse
 */
public class CatalanNivenRuns extends Sequence1 {

  private static final int CUTOFF_INDEX = 12;
  private static final long[] CATALAN = bases();
  private static final byte[] SMALL = weights();

  private final int mLength;
  private int mHighest = CUTOFF_INDEX;
  private int mRun;
  private long mN;
  private Z mLarge;

  /**
   * Construct the starts of qualifying runs.
   * @param length number of consecutive integers required
   */
  protected CatalanNivenRuns(final int length) {
    mLength = length;
  }

  private static long[] bases() {
    final List<Long> values = new ArrayList<>();
    for (int k = 1; ; ++k) {
      final Z value = Functions.CATALAN.z(k);
      if (value.bitLength() > 62) {
        return values.stream().mapToLong(Long::longValue).toArray();
      }
      values.add(value.longValueExact());
    }
  }

  private static byte[] weights() {
    final byte[] weights = new byte[(int) CATALAN[CUTOFF_INDEX]];
    int k = 0;
    for (int n = 1; n < weights.length; ++n) {
      if (n == CATALAN[k + 1]) {
        ++k;
      }
      weights[n] = (byte) (1 + weights[(int) (n - CATALAN[k])]);
    }
    return weights;
  }

  private int weight(long n) {
    int weight = 0;
    for (int k = mHighest; n >= SMALL.length; --k) {
      final long c = CATALAN[k];
      if (n >= c) {
        final long q = n / c;
        weight += q;
        n -= q * c;
      }
    }
    return weight + SMALL[(int) n];
  }

  private boolean accept(final boolean ok) {
    mRun = ok ? (mRun < mLength ? mRun + 1 : mLength) : 0;
    return mRun == mLength;
  }

  @Override
  public Z next() {
    while (mN < CATALAN[CATALAN.length - 1]) {
      ++mN;
      if (mN == CATALAN[mHighest + 1]) {
        ++mHighest;
      }
      if (accept(mN % weight(mN) == 0)) {
        return Z.valueOf(mN - mLength + 1L);
      }
    }
    if (mLarge == null) {
      mLarge = Z.valueOf(mN);
    }
    final A014420 digits = new A014420();
    while (true) {
      mLarge = mLarge.add(1);
      if (accept(mLarge.mod(digits.a(mLarge)).isZero())) {
        return mLarge.add(1L - mLength);
      }
    }
  }
}
