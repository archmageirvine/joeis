package irvine.oeis;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Coordinates of prime- and triangular-inflection quarter-circle walks.
 * @author Gregory Morse
 */
public class QToothpickWalk extends Sequence0 {

  /** Length and turn schedule. */
  protected enum Mode {
    PRIME, SCALED_PRIME, TRIANGULAR
  }

  private final Fast mPrime = new Fast();
  private final Mode mMode;
  private final boolean mYOnly;
  private long mStep = 0;
  private long mTriangular = 1;
  private long mRank = 1;
  private boolean mFlip = false;
  private boolean mPrimeBefore = false;
  private boolean mSecond = false;
  private boolean mInitial = true;
  private int mTurn = 1;
  private int mDx = 1;
  private int mDy = 1;
  private Z mX = Z.ZERO;
  private Z mY = Z.ZERO;

  /**
   * Construct the walk.
   * @param mode length and turn schedule
   * @param yOnly report only the vertical coordinate
   */
  protected QToothpickWalk(final Mode mode, final boolean yOnly) {
    mMode = mode;
    mYOnly = yOnly;
  }

  private void advance() {
    if (mStep > 0) {
      if (mMode == Mode.TRIANGULAR) {
        if (mStep == mTriangular) {
          mTriangular = Math.addExact(mTriangular, ++mRank);
          mFlip = !mFlip;
        } else {
          if (mFlip) {
            mTurn = -mTurn;
          }
          mFlip = false;
          turn();
        }
      } else {
        final boolean prime = mPrime.isPrime(mStep);
        if (!prime) {
          if (mStep > 5 && mPrimeBefore) {
            mTurn = -mTurn;
          }
          turn();
        }
        mPrimeBefore = prime;
      }
    }
    ++mStep;
    final long length = mMode == Mode.PRIME ? 1 : mStep;
    mX = mX.add(mDx * length);
    mY = mY.add(mDy * length);
  }

  private void turn() {
    final int dx = mDx;
    mDx = mTurn * mDy;
    mDy = -mTurn * dx;
  }

  @Override
  public Z next() {
    if (mYOnly) {
      if (!mInitial) {
        advance();
      }
      mInitial = false;
      return mY;
    }
    if (mSecond) {
      mSecond = false;
      final Z y = mY;
      advance();
      return y;
    }
    mSecond = true;
    return mX;
  }
}
