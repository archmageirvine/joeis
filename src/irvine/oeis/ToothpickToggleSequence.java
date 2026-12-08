package irvine.oeis;

import java.math.BigInteger;
import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Synchronous exactly-one-neighbour toggles of horizontal and vertical toothpicks.
 * @author Gregory Morse
 */
public class ToothpickToggleSequence extends Sequence0 {

  /** Statistic of the transition. */
  protected enum Mode {
    TOTAL, ON, OFF, NET
  }

  private final Mode mMode;
  private int mRadius = 32;
  private BigInteger[] mHorizontal = rows(mRadius);
  private BigInteger[] mVertical = rows(mRadius);
  private BigInteger[] mNewHorizontal = rows(mRadius);
  private BigInteger[] mNewVertical = rows(mRadius);
  private int mStage = -1;
  private long mTotal = 0;

  /**
   * Construct the required count.
   * @param mode transition statistic
   */
  protected ToothpickToggleSequence(final Mode mode) {
    mMode = mode;
  }

  private static BigInteger[] rows(final int radius) {
    final BigInteger[] r = new BigInteger[Math.addExact(Math.multiplyExact(2, radius), 3)];
    Arrays.fill(r, BigInteger.ZERO);
    return r;
  }

  private static BigInteger[] move(final BigInteger[] old, final int radius, final int displacement) {
    final BigInteger[] r = rows(radius);
    for (int k = 0; k < old.length; ++k) {
      r[k + displacement] = old[k].shiftLeft(displacement);
    }
    return r;
  }

  @Override
  public Z next() {
    if (++mStage == 0) {
      return Z.ZERO;
    }
    long born = 0;
    long removed = 0;
    if (mStage == 1) {
      mVertical[mRadius + 1] = BigInteger.ONE.shiftLeft(mRadius);
      born = 1;
    } else {
      if (mStage > mRadius) {
        final int oldRadius = mRadius;
        mRadius = Math.multiplyExact(mRadius, 2);
        mHorizontal = move(mHorizontal, mRadius, oldRadius);
        mVertical = move(mVertical, mRadius, oldRadius);
        mNewHorizontal = rows(mRadius);
        mNewVertical = rows(mRadius);
      }
      // One of two contacts is XOR. Vertical centres can toggle only
      // horizontal centres at y +/- 1, and conversely along the x axis.
      final int center = mRadius + 1;
      for (int k = center - mStage + 1; k < center + mStage; ++k) {
        final BigInteger h = mHorizontal[k];
        final BigInteger v = mVertical[k];
        final BigInteger th = mVertical[k - 1].xor(mVertical[k + 1]);
        final BigInteger tv = h.shiftLeft(1).xor(h.shiftRight(1));
        born += th.andNot(h).bitCount() + tv.andNot(v).bitCount();
        removed += th.and(h).bitCount() + tv.and(v).bitCount();
        mNewHorizontal[k] = h.xor(th);
        mNewVertical[k] = v.xor(tv);
      }
      BigInteger[] tmp = mHorizontal;
      mHorizontal = mNewHorizontal;
      mNewHorizontal = tmp;
      tmp = mVertical;
      mVertical = mNewVertical;
      mNewVertical = tmp;
    }
    mTotal += born - removed;
    switch (mMode) {
      case ON:
        return Z.valueOf(born);
      case OFF:
        return Z.valueOf(removed);
      case NET:
        return Z.valueOf(born - removed);
      default:
        return Z.valueOf(mTotal);
    }
  }
}
