package irvine.oeis.a403;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403308 Sum of the two squares covered by a 1 X 2 domino moving on a square spirally numbered infinite board by rotating 90 or 180 degrees around the center of one of its occupied squares, always to the unvisited position with the smallest sum.
 * @author Sean A. Irvine
 */
public class A403308 extends Sequence1 {

  // After Jens Ahlstr&ouml;m

  private static final class Point {
    private final Z mX;
    private final Z mY;

    Point(final Z x, final Z y) {
      mX = x;
      mY = y;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof Point)) {
        return false;
      }
      final Point other = (Point) obj;
      return mX.equals(other.mX) && mY.equals(other.mY);
    }

    @Override
    public int hashCode() {
      return Objects.hash(mX, mY);
    }
  }

  private static Z toN(final Point p) {
    final Z x = p.mX;
    final Z y = p.mY;
    if (x.isZero() && y.isZero()) {
      return Z.ONE;
    }
    final Z ax = x.abs();
    final Z ay = y.abs();
    final Z m = ax.max(ay);
    final Z inner = m.multiply(2).subtract(Z.ONE).square();
    if (x.equals(m) && !y.equals(m.negate())) {
      return inner.add(m).add(y);
    } else if (y.equals(m)) {
      return inner.add(m.multiply(2)).add(m.subtract(x));
    } else if (x.equals(m.negate())) {
      return inner.add(m.multiply(4)).add(m.subtract(y));
    }
    return inner.add(m.multiply(6)).add(x).add(m);
  }

  private static Set<Point> rotate(final Set<Point> pos, final Point pivot, final int angle) {
    final Set<Point> result = new HashSet<>();
    for (final Point p : pos) {
      final Z dx = p.mX.subtract(pivot.mX);
      final Z dy = p.mY.subtract(pivot.mY);
      final Z x;
      final Z y;
      if (angle == 1) {
        // 90 degrees clockwise
        x = pivot.mX.add(dy);
        y = pivot.mY.subtract(dx);
      } else if (angle == -1) {
        // 90 degrees counterclockwise
        x = pivot.mX.subtract(dy);
        y = pivot.mY.add(dx);
      } else {
        // 180 degrees
        x = pivot.mX.subtract(dx);
        y = pivot.mY.subtract(dy);
      }
      result.add(new Point(x, y));
    }
    return result;
  }

  private static final class Candidate {
    private final Set<Point> mPos;
    private final Z mSum;
    private final Z mLow;
    private final Z mHigh;

    Candidate(final Set<Point> pos) {
      mPos = pos;
      final List<Z> values = new ArrayList<>();
      Z sum = Z.ZERO;
      for (final Point p : pos) {
        final Z v = toN(p);
        values.add(v);
        sum = sum.add(v);
      }
      Collections.sort(values);
      mSum = sum;
      mLow = values.get(0);
      mHigh = values.get(1);
    }

    private boolean isBetterThan(final Candidate other) {
      int c = mSum.compareTo(other.mSum);
      if (c != 0) {
        return c < 0;
      }
      c = mLow.compareTo(other.mLow);
      if (c != 0) {
        return c > 0;
      }
      return mHigh.compareTo(other.mHigh) > 0;
    }
  }

  private Set<Point> mPos = new HashSet<>();
  private final Set<Set<Point>> mVisited = new HashSet<>();
  private boolean mStarted = false;

  /** Construct the sequence. */
  public A403308() {
    mPos.add(new Point(Z.ZERO, Z.ZERO));
    mPos.add(new Point(Z.ONE, Z.ZERO));
    mVisited.add(new HashSet<>(mPos));
  }

  @Override
  public Z next() {
    if (!mStarted) {
      mStarted = true;
      Z sum = Z.ZERO;
      for (final Point p : mPos) {
        sum = sum.add(toN(p));
      }
      return sum;
    }

    final Map<Set<Point>, Candidate> candidates = new HashMap<>();
    for (final Point pivot : mPos) {
      for (final int angle : new int[] {1, -1, 2}) {
        final Set<Point> candidate = rotate(mPos, pivot, angle);
        if (!mVisited.contains(candidate)) {
          candidates.putIfAbsent(candidate, new Candidate(candidate));
        }
      }
    }

    Candidate best = null;
    for (final Candidate candidate : candidates.values()) {
      if (best == null || candidate.isBetterThan(best)) {
        best = candidate;
      }
    }
    if (best == null) {
      return null;
    }
    mPos = best.mPos;
    mVisited.add(new HashSet<>(mPos));
    return best.mSum;
  }
}
