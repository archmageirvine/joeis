package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Y-toothpick growth with three oriented neighbors.
 * @author Gregory Morse
 */
public class YToothpickSequence extends Sequence0 {

  private final ToothpickLattice mOccupied = new ToothpickLattice();
  private final ToothpickLattice mPending = new ToothpickLattice();
  private final ToothpickLattice mBlocked = new ToothpickLattice();
  private long[] mFront = new long[16];
  private long[] mNext = new long[16];
  private int mSize = 1;
  private int mNextSize;
  private long mTotal = 0;
  private boolean mStarted = false;

  /** Construct the Y-toothpick count. */
  protected YToothpickSequence() {
    mOccupied.add(0, 0);
  }

  private void append(final int x, final int y) {
    if (!mOccupied.contains(x, y)) {
      if (mPending.add(x, y)) {
        if (mNextSize == mNext.length) {
          mNext = Arrays.copyOf(mNext, 2 * mNext.length);
        }
        mNext[mNextSize++] = ToothpickLattice.point(x, y);
      } else {
        mBlocked.add(x, y);
      }
    }
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      return Z.ZERO;
    }
    mTotal += mSize;
    mNextSize = 0;
    for (int k = 0; k < mSize; ++k) {
      final int x = ToothpickLattice.x(mFront[k]);
      final int y = ToothpickLattice.y(mFront[k]);
      append(x + 1, y);
      append(x, y + 1);
      append(x - 1, y - 1);
    }
    mSize = 0;
    for (int k = 0; k < mNextSize; ++k) {
      final long p = mNext[k];
      final int x = ToothpickLattice.x(p);
      final int y = ToothpickLattice.y(p);
      mOccupied.add(x, y);
      mPending.remove(x, y);
      if (mBlocked.contains(x, y)) {
        mBlocked.remove(x, y);
      } else {
        mNext[mSize++] = p;
      }
    }
    final long[] tmp = mFront;
    mFront = mNext;
    mNext = tmp;
    return Z.valueOf(mTotal);
  }
}
