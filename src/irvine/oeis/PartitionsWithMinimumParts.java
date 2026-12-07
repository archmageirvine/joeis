package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;

/**
 * Counts partitions with at least a given number of parts, optionally requiring distinct parts.
 * @author Gregory Morse
 */
public class PartitionsWithMinimumParts extends AbstractSequence {
  private final A008284 mPartitions = new A008284();
  private final int mMinimum;
  private final boolean mDistinct;
  private long mN;

  /**
   * Construct the sequence.
   * @param offset first integer to partition
   * @param minimum minimum number of parts
   * @param distinct whether the parts must be distinct
   */
  public PartitionsWithMinimumParts(final int offset, final int minimum, final boolean distinct) {
    super(offset);
    mN = offset - 1L;
    mMinimum = minimum;
    mDistinct = distinct;
  }

  @Override
  public Z next() {
    ++mN;
    if (mN == 0) {
      return mMinimum == 0 ? Z.ONE : Z.ZERO;
    }
    Z total = (mDistinct ? Functions.DISTINCT_PARTITIONS : Functions.PARTITIONS).z(mN);
    for (long k = 1; k < mMinimum; ++k) {
      final long n = mDistinct ? mN - k * (k - 1) / 2 : mN;
      if (n >= k) {
        total = total.subtract(mPartitions.a(n, k));
      }
    }
    return total;
  }
}
