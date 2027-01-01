package irvine.oeis.a351;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A351003 Number of integer partitions y of n such that y_i = y_{i+1} for all even i.
 * @author Gregory Morse
 */
public class A351003 extends Sequence0 {

  /** Allowed gaps between adjacent parts. */
  protected enum Gap {
    /** Equal parts. */
    ZERO,
    /** No restriction. */
    ANY,
    /** Unequal parts. */
    POSITIVE,
    /** A difference of one or two. */
    ONE_OR_TWO
  }

  /** Allowed partition lengths. */
  protected enum Length {
    /** Both parities. */
    ALL,
    /** Even lengths. */
    EVEN,
    /** Odd lengths. */
    ODD
  }

  private final Gap mOdd;
  private final Gap mEven;
  private final Length mLength;
  private Z[] mCounts = new Z[0];
  private int mN = -1;

  protected A351003(final Gap odd, final Gap even, final Length length) {
    mOdd = odd;
    mEven = even;
    mLength = length;
  }

  /** Construct the sequence. */
  public A351003() {
    this(Gap.ANY, Gap.ZERO, Length.ALL);
  }

  private void expand(final int size) {
    mCounts = new Z[size];
    Arrays.fill(mCounts, Z.ZERO);
    if (mLength != Length.ODD) {
      mCounts[0] = Z.ONE;
    }
    final Z[] ways = new Z[size];
    Arrays.fill(ways, Z.ZERO);
    ways[0] = Z.ONE;
    final Z[] last = new Z[size];
    int shift = 0;
    for (int k = 1; k < size - shift; ++k) {
      final boolean even = (k & 1) == 0;
      final Gap gap = even ? mEven : mOdd;
      final boolean include = mLength == Length.ALL || even == (mLength == Length.EVEN);
      // A gap of d after part k contributes k*d. The last part
      // is positive regardless of the restriction on internal gaps.
      if (include && (gap == Gap.ZERO || gap == Gap.ONE_OR_TWO)) {
        for (int j = k; j < size - shift; ++j) {
          last[j] = j < 2 * k ? ways[j - k] : ways[j - k].add(last[j - k]);
          if (shift + j >= mN) {
            mCounts[shift + j] = mCounts[shift + j].add(last[j]);
          }
        }
      }
      if (gap == Gap.ONE_OR_TWO) {
        shift += k;
        for (int j = size - shift - 1; j >= k; --j) {
          ways[j] = ways[j].add(ways[j - k]);
        }
      } else if (gap != Gap.ZERO) {
        for (int j = k; j < size - shift; ++j) {
          if (include && shift + j >= mN) {
            mCounts[shift + j] = mCounts[shift + j].add(ways[j - k]);
          }
          // A larger index cannot use coefficients past this degree.
          if (j < size - shift - k) {
            ways[j] = ways[j].add(ways[j - k]);
          }
        }
        if (gap == Gap.POSITIVE) {
          shift += k;
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      expand(Math.addExact(mN, Math.max(32, mN / 3)));
    }
    return mCounts[mN];
  }
}
