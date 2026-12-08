package irvine.oeis.a326;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Lattice points in graded order and their lines in the 13 queen directions.
 * @author Gregory Morse
 */
class CubeLineTraversal {

  static final class Direction {
    private final int mDx;
    private final int mDy;
    private final int mDz;

    private Direction(final int dx, final int dy, final int dz) {
      mDx = dx;
      mDy = dy;
      mDz = dz;
    }

    long line(final CubeLineTraversal p) {
      return mDx != 0 ? pair(p.y() - mDy * p.x(), p.z() - mDz * p.x())
        : mDy != 0 ? pair(p.x(), p.z() - mDz * p.y()) : pair(p.x(), p.y());
    }
  }

  static final List<Direction> DIRECTIONS = directions();

  private static List<Direction> directions() {
    final List<Direction> result = new ArrayList<>();
    for (int x = 0; x <= 1; ++x) {
      for (int y = -1; y <= 1; ++y) {
        for (int z = -1; z <= 1; ++z) {
          if (x > 0 || y > 0 || y == 0 && z > 0) {
            result.add(new Direction(x, y, z));
          }
        }
      }
    }
    return List.copyOf(result);
  }

  static long pair(final int a, final int b) {
    return ((long) a << 32) | Integer.toUnsignedLong(b);
  }

  private int mTotal = 0;
  private int mXY = 0;
  private int mX = -1;

  void advance() {
    if (mX < mXY) {
      ++mX;
    } else if (mXY < mTotal) {
      mX = 0;
      ++mXY;
    } else {
      mX = 0;
      mXY = 0;
      mTotal = Math.incrementExact(mTotal);
    }
  }

  int x() {
    return mX;
  }

  int y() {
    return mXY - mX;
  }

  int z() {
    return mTotal - mXY;
  }

  Z index() {
    final Z earlier = Z.valueOf(mTotal).multiply(mTotal + 1L).multiply(mTotal + 2L).divide(6);
    return earlier.add((long) mXY * (mXY + 1L) / 2 + mX);
  }
}
