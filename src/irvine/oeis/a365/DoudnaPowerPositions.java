package irvine.oeis.a365;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positions of positive perfect powers in the mirrored Doudna sequence.
 * @author Gregory Morse
 */
public class DoudnaPowerPositions extends Sequence1 {

  private final int mExponent;
  private final List<Z> mCounts = new ArrayList<>();
  private boolean mFirst = true;
  private int mLength = 0;
  private Z mRank = Z.ZERO;

  /**
   * Construct the sequence for a specified exponent.
   * @param exponent positive exponent
   */
  protected DoudnaPowerPositions(final int exponent) {
    mExponent = exponent;
    mCounts.add(Z.ONE);
  }

  private Z count(final int n) {
    if (n < 0) {
      return Z.ZERO;
    }
    while (mCounts.size() <= n) {
      final int k = mCounts.size();
      mCounts.add(mCounts.get(k - 1).add(count(k - mExponent)));
    }
    return mCounts.get(n);
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    while (mRank.compareTo(count(mLength)) >= 0) {
      mRank = mRank.subtract(count(mLength++));
    }
    // In the unmirrored rank, the runs of ones have length divisible
    // by the exponent. Mirroring gives the prefix 1 followed by e-1
    // zero bits, and then arbitrary blocks of 1 or e zero bits.
    Z result = Z.ONE.shiftLeft(mExponent - 1);
    Z rank = mRank;
    mRank = mRank.add(1);
    for (int remaining = mLength; remaining > 0;) {
      final Z zeros = count(remaining - mExponent);
      if (rank.compareTo(zeros) < 0) {
        result = result.shiftLeft(mExponent);
        remaining -= mExponent;
      } else {
        rank = rank.subtract(zeros);
        result = result.multiply2().add(1);
        --remaining;
      }
    }
    return result;
  }
}
