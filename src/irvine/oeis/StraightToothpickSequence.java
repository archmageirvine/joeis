package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Straight toothpicks on a square or triangular lattice with periodic axes.
 * @author Gregory Morse
 */
public class StraightToothpickSequence extends Sequence0 {

  /** Growth and output rule. */
  protected enum Mode {
    SEGMENTS, CYCLIC, WORD
  }

  private static final int[] DX = {1, -1, 2};
  private static final int[] DY = {1, 1, 0};
  private final int[] mWord;
  private final Mode mMode;
  private final ToothpickLattice mOccupied = new ToothpickLattice();
  private final ToothpickLattice mPending = new ToothpickLattice();
  private final ToothpickLattice mCollision = new ToothpickLattice();
  private final ToothpickLattice[] mAxis = {new ToothpickLattice(), new ToothpickLattice()};
  private long[] mFront = new long[16];
  private long[] mNext = new long[16];
  private int mSize = 1;
  private int mNextSize;
  private int mStage = -1;
  private long mTotal = 0;

  /**
   * Construct a count for a given repeating word of axes.
   * @param mode choice of growth and output rule
   * @param word indices of the three axes
   */
  protected StraightToothpickSequence(final Mode mode, final int... word) {
    mMode = mode;
    mWord = word.clone();
  }

  private void append(final int x, final int y) {
    if (mPending.add(x, y)) {
      if (mNextSize == mNext.length) {
        mNext = Arrays.copyOf(mNext, 2 * mNext.length);
      }
      mNext[mNextSize++] = ToothpickLattice.point(x, y);
    } else if (mMode != Mode.CYCLIC) {
      mCollision.add(x, y);
    }
  }

  private void appendCyclic(final int x, final int y, final int dx, final int dy) {
    // Both the center and the far endpoint must be free of old centers.
    if (!mOccupied.contains(x, y) && !mOccupied.contains(x + dx, y + dy)) {
      append(x, y);
    }
  }

  private void appendEndpoint(final int x, final int y) {
    if (!mOccupied.contains(x, y)) {
      append(x, y);
    }
  }

  private void countSegment(final int x, final int y, final int dir) {
    final ToothpickLattice axis = mAxis[dir];
    final int dx = 2 * dir;
    final int dy = 2 - dx;
    // Every contact along the same axis joins two collinear runs.
    if (axis.contains(x + dx, y + dy)) {
      --mTotal;
    }
    if (axis.contains(x - dx, y - dy)) {
      --mTotal;
    }
    axis.add(x, y);
  }

  @Override
  public Z next() {
    if (++mStage == 0) {
      return Z.ZERO;
    }
    mTotal += mSize;
    final int dir = mWord[(mStage - (mMode == Mode.CYCLIC ? 0 : 1)) % mWord.length];
    final int dx = mMode == Mode.SEGMENTS ? dir : DX[dir];
    final int dy = mMode == Mode.SEGMENTS ? 1 - dir : DY[dir];
    mNextSize = 0;
    // For ordinary endpoint growth, both arrivals in the same round
    // and points covered in an earlier round prevent a new toothpick.
    if (mMode != Mode.CYCLIC) {
      for (int k = 0; k < mSize; ++k) {
        final int x = ToothpickLattice.x(mFront[k]);
        final int y = ToothpickLattice.y(mFront[k]);
        appendEndpoint(x + dx, y + dy);
        appendEndpoint(x - dx, y - dy);
        if (mMode == Mode.SEGMENTS) {
          countSegment(x, y, dir);
        }
      }
    }
    for (int k = 0; k < mSize; ++k) {
      mOccupied.add(ToothpickLattice.x(mFront[k]), ToothpickLattice.y(mFront[k]));
    }
    if (mMode == Mode.CYCLIC) {
      for (int k = 0; k < mSize; ++k) {
        final int x = ToothpickLattice.x(mFront[k]);
        final int y = ToothpickLattice.y(mFront[k]);
        appendCyclic(x + dx, y + dy, dx, dy);
        appendCyclic(x - dx, y - dy, -dx, -dy);
      }
    }
    mSize = 0;
    for (int k = 0; k < mNextSize; ++k) {
      final long p = mNext[k];
      final int x = ToothpickLattice.x(p);
      final int y = ToothpickLattice.y(p);
      mPending.remove(x, y);
      if (mMode != Mode.CYCLIC) {
        if (!mOccupied.add(x, y) || mCollision.contains(x, y)) {
          if (mCollision.contains(x, y)) {
            mCollision.remove(x, y);
          }
          continue;
        }
      }
      mNext[mSize++] = p;
    }
    final long[] tmp = mFront;
    mFront = mNext;
    mNext = tmp;
    return Z.valueOf(mTotal);
  }
}
