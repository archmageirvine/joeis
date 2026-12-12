package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coordinates of a walk specified by its cardinal directions.
 * @author Gregory Morse
 */
abstract class GridCurve extends Sequence0 {

  private static final int[] DX = {1, 0, -1, 0};
  private static final int[] DY = {0, 1, 0, -1};
  private final boolean mYCoordinate;
  private long mX = 0;
  private long mY = 0;
  private long mN = 0;

  GridCurve(final boolean y) {
    mYCoordinate = y;
  }

  abstract int direction(long n);

  @Override
  public Z next() {
    final Z res = Z.valueOf(mYCoordinate ? mY : mX);
    final int d = direction(mN++);
    mX += DX[d];
    mY += DY[d];
    return res;
  }
}
