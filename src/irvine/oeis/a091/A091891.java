package irvine.oeis.a091;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A091891 Number of partitions of n into parts which are a sum of exactly as many distinct powers of 2 as n has 1's in its binary representation.
 * @author Gregory Morse
 */
public class A091891 extends AbstractSequence {

  private final boolean mAll;
  private int mN;
  private Z[] mCounts = {Z.ONE};

  /**
   * Construct the sequence.
   * @param offset first index
   * @param all sum over all common binary weights instead of requiring the weight of the target
   */
  protected A091891(final int offset, final boolean all) {
    super(offset);
    mN = offset - 1;
    mAll = all;
  }

  /** Construct the sequence. */
  public A091891() {
    this(0, false);
  }

  private void extend(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = Z.ONE;
    final Z[] ways = new Z[limit + 1];
    for (int weight = 1; weight <= Integer.SIZE - Integer.numberOfLeadingZeros(limit); ++weight) {
      Arrays.fill(ways, Z.ZERO);
      ways[0] = Z.ONE;
      for (int k = 1; k <= limit; ++k) {
        if (Integer.bitCount(k) == weight) {
          for (int j = k; j <= limit; ++j) {
            if (!ways[j - k].isZero()) {
              ways[j] = ways[j].add(ways[j - k]);
            }
          }
        }
      }
      for (int n = 1; n <= limit; ++n) {
        if (mAll || Integer.bitCount(n) == weight) {
          mCounts[n] = mCounts[n].add(ways[n]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      extend(Math.max(2, 2 * (mN - 1)));
    }
    return mCounts[mN];
  }
}
