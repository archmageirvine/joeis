package irvine.oeis;

import java.util.function.IntFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Partitions in which the number of copies of each part is bounded
 * by a function of its size.
 * @author Gregory Morse
 */
public class PartMultiplicityLimits extends Sequence0 {

  private final IntFunction<Z> mLimit;
  private final boolean mOdd;
  private final boolean mIncreasing;
  private Z[] mCounts = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param limit maximum multiplicity of a part
   * @param odd restrict to odd parts
   * @param increasing whether the limit is nondecreasing
   */
  public PartMultiplicityLimits(final IntFunction<Z> limit, final boolean odd, final boolean increasing) {
    mLimit = limit;
    mOdd = odd;
    mIncreasing = increasing;
  }

  private void expand(final int size) {
    mCounts = new Z[size];
    for (int j = 0; j < size; ++j) {
      mCounts[j] = (mOdd ? Functions.DISTINCT_PARTITIONS : Functions.PARTITIONS).z(j);
    }
    // Cancel multiplicities above b(k) by multiplying the unrestricted
    // series by 1 - x^(k*(b(k)+1)) for every allowed size k.
    for (int k = 1; k < size; k += mOdd ? 2 : 1) {
      final Z copies = mLimit.apply(k).add(1);
      if (copies.compareTo(Z.valueOf((size - 1) / k)) > 0) {
        if (mIncreasing) {
          break;
        }
      } else {
        final int shift = k * copies.intValueExact();
        for (int j = size - 1; j >= shift; --j) {
          mCounts[j] = mCounts[j].subtract(mCounts[j - shift]);
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand(Math.max(16, 2 * mN));
    }
    return mCounts[mN];
  }
}
