package irvine.oeis.a337;

import java.util.Arrays;
import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.array.DynamicLongArray;

/**
 * A337642 Coordination sequence for Even Conant Lattice with respect to origin.
 * @author Gregory Morse
 */
public class A337642 extends Sequence0 {

  private BitSet[] mVertical;
  private BitSet[] mHorizontal;
  private BitSet[] mSeen = new BitSet[0];
  private int mWidth;
  private DynamicLongArray mCurrent = new DynamicLongArray();
  private DynamicLongArray mNext = new DynamicLongArray();
  private int mCurrentSize = 1;
  private int mNextSize;
  private boolean mFirst = true;

  /** Construct the sequence. */
  public A337642() {
    build(16);
    mCurrent.set(0, 0);
    mark(0, 0);
  }

  private static BitSet[] streets(final int width) {
    final BitSet[] streets = new BitSet[width];
    for (int j = 0; j < width; ++j) {
      streets[j] = new BitSet();
    }
    streets[0].set(0, width);
    return streets;
  }

  private static void cuts(final BitSet[] parallel, final BitSet[] transverse, final int step) {
    for (int a = step / 2; a < parallel.length; a += step) {
      // The alternating intervals begin at the first transverse crossing.
      int start = -1;
      for (int b = 0; b < transverse.length; ++b) {
        if (transverse[b].get(a)) {
          if (start < 0) {
            start = b;
          } else {
            parallel[a].set(start, b);
            start = -1;
          }
        }
      }
      if (start >= 0) {
        parallel[a].set(start, transverse.length);
      }
    }
  }

  private void build(final int width) {
    mVertical = streets(width);
    mHorizontal = streets(width);
    for (int step = width; step >= 2; step /= 2) {
      cuts(mVertical, mHorizontal, step);
      cuts(mHorizontal, mVertical, step);
    }
    // Doubling introduces no coarser crossing inside the old square.
    // The finer cuts there depend only on crossings below or to the left.
    mWidth = width;
    mSeen = Arrays.copyOf(mSeen, width);
  }

  private boolean mark(final int x, final int y) {
    if (mSeen[x] == null) {
      mSeen[x] = new BitSet();
    }
    if (mSeen[x].get(y)) {
      return false;
    }
    mSeen[x].set(y);
    return true;
  }

  private boolean horizontal(final int x, final int y) {
    return x >= 0 && mHorizontal[y].get(x);
  }

  private boolean vertical(final int x, final int y) {
    return y >= 0 && mVertical[x].get(y);
  }

  private void follow(final int x, final int y, final int dx, final int dy) {
    int a = x;
    int b = y;
    while (dx == 0 ? vertical(a, b + Math.min(dy, 0)) : horizontal(a + Math.min(dx, 0), b)) {
      a += dx;
      b += dy;
      if (a == mWidth || b == mWidth) {
        build(Math.multiplyExact(mWidth, 2));
      }
      if ((horizontal(a, b) || horizontal(a - 1, b)) && (vertical(a, b) || vertical(a, b - 1))) {
        if (mark(a, b)) {
          mNext.set(mNextSize++, ((long) a << Integer.SIZE) | b);
        }
        // A graph edge ends at the next corner, whether or not it was visited.
        return;
      }
    }
  }

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
    } else {
      mNextSize = 0;
      for (int j = 0; j < mCurrentSize; ++j) {
        final long point = mCurrent.get(j);
        final int x = (int) (point >>> Integer.SIZE);
        final int y = (int) point;
        follow(x, y, 1, 0);
        follow(x, y, -1, 0);
        follow(x, y, 0, 1);
        follow(x, y, 0, -1);
      }
      final DynamicLongArray old = mCurrent;
      mCurrent = mNext;
      mNext = old;
      mCurrentSize = mNextSize;
    }
    return Z.valueOf(mCurrentSize);
  }
}
