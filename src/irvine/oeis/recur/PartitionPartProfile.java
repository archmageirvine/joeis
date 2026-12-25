package irvine.oeis.recur;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.SegmentedPrimeIterator;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.LongDynamicIntArray;

/**
 * Products derived from the total occurrences of each part over partitions of a weight.
 * @author Gregory Morse
 */
public class PartitionPartProfile extends Sequence0 {

  /** Statistic of the occurrence profile. */
  protected enum Mode {
    /** Product of all parts. */
    PART_PRODUCT,
    /** Product of the Heinz numbers. */
    HEINZ_PRODUCT,
    /** Heinz number of the partition of all positive multiplicities. */
    MULTIPLICITIES
  }

  private final boolean mDistinct;
  private final Mode mMode;
  private final SegmentedPrimeIterator mSieve;
  private final LongDynamicIntArray mSmall = new LongDynamicIntArray();
  private final Map<Long, Long> mWide = new HashMap<>();
  private long mRank = 0;
  private int mN = -1;

  /**
   * Construct a part profile.
   * @param distinct whether to restrict to distinct parts
   * @param mode statistic of the profile
   */
  protected PartitionPartProfile(final boolean distinct, final Mode mode) {
    mDistinct = distinct;
    mMode = mode;
    mSieve = mode == Mode.MULTIPLICITIES ? new SegmentedPrimeIterator() : null;
  }

  private Z occurrence(final int part) {
    Z count = Z.ZERO;
    for (int weight = mN - part, sign = 1; weight >= 0; weight -= part, sign = -sign) {
      if (mDistinct) {
        final Z q = Functions.DISTINCT_PARTITIONS.z(weight);
        count = sign > 0 ? count.add(q) : count.subtract(q);
      } else {
        count = count.add(Functions.PARTITIONS.z(weight));
      }
    }
    return count;
  }

  private Z prime(final long rank) {
    while (mRank < rank) {
      final long p = mSieve.nextPrime();
      ++mRank;
      if (p <= 0xFFFFFFFFL) {
        mSmall.set(mRank, (int) p);
      } else {
        mWide.put(mRank, p);
      }
    }
    return Z.valueOf(rank < mSmall.length() ? Integer.toUnsignedLong(mSmall.get(rank)) : mWide.get(rank));
  }

  @Override
  public Z next() {
    ++mN;
    Z result = Z.ONE;
    for (int part = 1; part <= mN; ++part) {
      final Z count = occurrence(part);
      if (!count.isZero()) {
        switch (mMode) {
          case MULTIPLICITIES:
            result = result.multiply(prime(count.longValueExact()));
            break;
          case HEINZ_PRODUCT:
            result = result.multiply(Functions.PRIME.z(part).pow(count));
            break;
          default:
            result = result.multiply(Z.valueOf(part).pow(count));
            break;
        }
      }
    }
    return result;
  }
}
