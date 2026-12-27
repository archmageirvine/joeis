package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.TernaryWord;

/**
 * Irregular rows defined by a ternary digit mask.
 * @author Gregory Morse
 */
public class TernaryMaskRows extends Sequence0 {

  /** Ordinary nonzero trits. */
  public static final int SUPPORT = 0;
  /** Balanced nonzero trits. */
  public static final int BALANCED_SUPPORT = 1;
  /** Balanced positive trits. */
  public static final int BALANCED_ONES = 2;
  /** Subsets of the nonzero trits of a balanced word. */
  public static final int SUBWORD = 3;

  private final int mMode;
  private final List<Z> mSteps = new ArrayList<>();
  private long mRow = -1;
  private Z mRank = Z.ZERO;
  private Z mLimit = Z.ZERO;
  private Z mBase;

  /**
   * Construct the rows.
   * @param mode mask interpretation
   */
  protected TernaryMaskRows(final int mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    if (mRank.equals(mLimit)) {
      ++mRow;
      final String mask = mMode == SUBWORD ? TernaryWord.digits(mRow, true) : Long.toBinaryString(mRow);
      mSteps.clear();
      mBase = Z.ZERO;
      Z w = Z.ONE;
      for (int k = mask.length() - 1; mRow != 0 && k >= 0; --k) {
        final char d = mask.charAt(k);
        if (mMode == SUBWORD) {
          if (d == '2') {
            mBase = mBase.subtract(w);
          }
          if (d != '0') {
            mSteps.add(w);
          }
        } else if (mMode == BALANCED_ONES) {
          if (d == '1') {
            mBase = mBase.add(w);
          } else {
            mBase = mBase.subtract(w);
            mSteps.add(w);
          }
        } else if (d == '1') {
          if (mMode == BALANCED_SUPPORT && k > 0) {
            mBase = mBase.subtract(w);
            mSteps.add(w.multiply2());
          } else {
            mBase = mBase.add(w);
            if (mMode == SUPPORT) {
              mSteps.add(w);
            }
          }
        }
        w = w.multiply(3);
      }
      mRank = Z.ZERO;
      mLimit = Z.ONE.shiftLeft(mSteps.size());
    }
    Z res = mBase;
    for (int k = 0; k < mSteps.size(); ++k) {
      if (mRank.testBit(k)) {
        res = res.add(mSteps.get(k));
      }
    }
    mRank = mRank.add(1);
    return res;
  }

  /**
   * Find the position of a nonnegative value in a mask table.
   * @param n value
   * @param mode mask interpretation
   * @return zero-based position
   */
  public static Z index(final long n, final int mode) {
    if (n == 0) {
      return Z.ZERO;
    }
    final String word = TernaryWord.digits(n, mode != SUPPORT);
    final StringBuilder mask = new StringBuilder();
    Z rank = Z.ZERO;
    for (int k = 0; k < word.length(); ++k) {
      final char d = word.charAt(k);
      final boolean one = mode == BALANCED_ONES ? d == '1' : d != '0';
      mask.append(one ? '1' : '0');
      if (mode == BALANCED_ONES ? !one : one && (mode == SUPPORT || k > 0)) {
        final boolean upper = mode == BALANCED_ONES ? d == '0' : mode == SUPPORT ? d == '2' : d == '1';
        rank = rank.multiply2().add(upper ? 1 : 0);
      }
    }
    final boolean ones = mode == BALANCED_ONES;
    Z power = Z.THREE.pow(mask.length() - 1);
    Z start = ones ? power.add(1).divide2() : Z.ZERO;
    int prefix = ones ? 1 : 0;
    for (int k = ones ? 1 : 0; k < mask.length(); ++k) {
      if (ones || k > 0) {
        power = power.divide(3);
      }
      if (mask.charAt(k) == '1') {
        start = start.add(power.shiftLeft(prefix));
        if (!ones) {
          ++prefix;
        }
      } else if (ones) {
        ++prefix;
      }
    }
    return (mode == BALANCED_SUPPORT ? start.add(1).divide2() : start).add(rank);
  }
}
