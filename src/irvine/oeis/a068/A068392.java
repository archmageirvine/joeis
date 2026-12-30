package irvine.oeis.a068;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A068392 Number of partitions of n X n checkerboard into two edgewise-connected sets, counting partitions equal under rotation or reflection only once.
 * @author Gregory Morse
 */
public class A068392 extends Sequence1 {

  // A minimal edge cut corresponds to a simple cycle in the planar dual.
  // Split the outer face into boundary ports, so its cycles become paths.
  private int mN = 1;
  private int[] mPath;
  private int[] mSteps;
  private boolean[] mUsed;
  private int[][] mImages;
  private Z mCount;

  private boolean boundary(final int v) {
    return v < mN || v >= mN * (mN - 1) || v % mN == 0 || v % mN == mN - 1;
  }

  private boolean canonical(final int length, final boolean closed) {
    for (final int[] map : mImages) {
      int start = 0;
      if (closed) {
        for (int k = 1; k < length; ++k) {
          if (map[mPath[k]] < map[mPath[start]]) {
            start = k;
          }
        }
      }
      for (int dir = 1; dir >= -1; dir -= 2) {
        int pos = closed || dir == 1 ? start : length - 1;
        for (int k = 0; k < length; ++k) {
          final int v = map[mPath[pos]];
          if (v != mPath[k]) {
            if (v < mPath[k]) {
              return false;
            }
            break;
          }
          pos = (pos + dir + length) % length;
        }
      }
    }
    return true;
  }

  private void walk(final int v, final int depth, final boolean closed) {
    mPath[depth] = v;
    mUsed[v] = true;
    for (final int step : mSteps) {
      final int w = v + step;
      if (boundary(w)) {
        if (!closed && w > mPath[0]) {
          mPath[depth + 1] = w;
          if (canonical(depth + 2, false)) {
            mCount = mCount.add(1);
          }
        }
      } else if (closed && w == mPath[0]) {
        if (depth >= 3 && mPath[1] < v && canonical(depth + 1, true)) {
          mCount = mCount.add(1);
        }
      } else if (!mUsed[w] && (!closed || w > mPath[0])) {
        walk(w, depth + 1, closed);
      }
    }
    mUsed[v] = false;
  }

  @Override
  public Z next() {
    ++mN;
    mCount = Z.ZERO;
    final int size = mN * mN;
    mPath = new int[size];
    mSteps = new int[] {1, -1, mN, -mN};
    mUsed = new boolean[size];
    mImages = new int[8][size];
    for (int v = 0; v < size; ++v) {
      int x = v % mN;
      int y = v / mN;
      for (int k = 0; k < 4; ++k) {
        mImages[k][v] = y * mN + x;
        mImages[k + 4][v] = x * mN + y;
        final int t = x;
        x = mN - 1 - y;
        y = t;
      }
    }
    // A least representative of an open path starts on the top edge.
    for (int x = 1; x < mN - 1; ++x) {
      mPath[0] = x;
      walk(x + mN, 1, false);
    }
    for (int v = 0; v < size; ++v) {
      if (!boundary(v)) {
        walk(v, 0, true);
      }
    }
    return mCount;
  }
}
