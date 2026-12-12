package irvine.oeis.a307;

import java.util.ArrayList;
import java.util.List;
import java.util.function.ToLongFunction;

import irvine.math.lattice.EisensteinSpiral;
import irvine.math.lattice.EisensteinSpiral.Point;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Enumerate lattice points by distance from the origin, then by polar angle.
 * @author Gregory Morse
 */
class RadialEisensteinSequence extends Sequence0 {

  private final ToLongFunction<Point> mCoordinate;
  private final List<Point> mPoints = new ArrayList<>();
  private int mPosition = 0;
  private long mRadius = 0;

  RadialEisensteinSequence(final ToLongFunction<Point> coordinate) {
    mCoordinate = coordinate;
  }

  private static boolean secondHalf(final Point p) {
    return p.y() < 0 || p.y() == 0 && p.x() < 0;
  }

  private static int compare(final Point a, final Point b) {
    final int cn = Long.compare(a.norm(), b.norm());
    if (cn != 0) {
      return cn;
    }
    if (secondHalf(a) != secondHalf(b)) {
      return secondHalf(a) ? 1 : -1;
    }
    return Long.compare(a.y() * b.x(), a.x() * b.y());
  }

  private void advance() {
    final long previous = mRadius == 0 ? -1 : mRadius * mRadius;
    mRadius = mRadius == 0 ? 1 : 2 * mRadius;
    final long limit = mRadius * mRadius;
    // The disk lies strictly inside the hexagon of twice its radius.
    final long shell = 2 * mRadius;
    mPoints.clear();
    for (long n = 0; n <= 3 * shell * (shell + 1); ++n) {
      final Point p = EisensteinSpiral.point(n);
      final long norm = p.norm();
      if (norm > previous && norm <= limit) {
        mPoints.add(p);
      }
    }
    mPoints.sort(RadialEisensteinSequence::compare);
    mPosition = 0;
  }

  @Override
  public Z next() {
    if (mPosition == mPoints.size()) {
      advance();
    }
    return Z.valueOf(mCoordinate.applyAsLong(mPoints.get(mPosition++)));
  }
}
