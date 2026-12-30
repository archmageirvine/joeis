package irvine.oeis.a307;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A307446 First coordinate of a contiguous path on the odd-numbered points of a square lattice leading to a distance-limited bijection with the even-numbered points of a square lattice rotated by Pi/6 around the common point (0,0). A307447 gives the second coordinate.
 * @author Gregory Morse
 */
public class A307446 extends Sequence1 {

  private static final long[] DX = {1, 0, -1, 0};
  private static final long[] DY = {0, 1, 0, -1};
  private final boolean mRotated;
  private final boolean mVertical;
  private long mX = 1;
  private long mY = 1;
  private long mPrevX = 0;
  private long mPrevY = 1;

  /**
   * Select the lattice and coordinate.
   * @param rotated use the rotated lattice in units of two
   * @param vertical use the vertical coordinate
   */
  protected A307446(final boolean rotated, final boolean vertical) {
    mRotated = rotated;
    mVertical = vertical;
  }

  /** Construct the sequence. */
  public A307446() {
    this(false, false);
  }

  private static long nearest(final long i, final long j) {
    // Round (i sqrt(3) + j) / 4.
    final Z r = Z.valueOf(i).square().multiply(3).sqrt();
    return Math.floorDiv((i < 0 ? -r.longValueExact() - 1 : r.longValueExact()) + j + 2, 4);
  }

  // Squared distance to the rotated point, represented exactly as a + b sqrt(3).
  private static final class Distance implements Comparable<Distance> {
    private final Z mA;
    private final Z mB;

    private Distance(final long x, final long y, final long u, final long v) {
      final Z i = Z.valueOf(x);
      final Z j = Z.valueOf(y);
      final Z s = Z.valueOf(u);
      final Z t = Z.valueOf(v);
      mA = i.square().add(j.square()).add(s.square().add(t.square()).multiply(4)).add(i.multiply(v).subtract(j.multiply(u)).multiply2());
      mB = i.multiply(u).add(j.multiply(v)).multiply(-2);
    }

    private static int sign(final Z a, final Z b) {
      if (a.isZero() || a.signum() == b.signum()) {
        return b.signum();
      }
      return a.signum() * a.square().compareTo(b.square().multiply(3));
    }

    private boolean close() {
      return sign(mA.subtract(2), mB) < 0;
    }

    @Override
    public int compareTo(final Distance other) {
      return sign(mA.subtract(other.mA), mB.subtract(other.mB));
    }
  }

  @Override
  public Z next() {
    long result = mVertical ? mY : mX;
    Distance best = null;
    long bx = 0;
    long by = 0;
    for (int d = 0; d < DX.length; ++d) {
      final long x = mX + DX[d];
      final long y = mY + DY[d];
      if (x != mPrevX || y != mPrevY) {
        final long u = nearest(x, y);
        final long v = nearest(y, -x);
        if (new Distance(mX, mY, u, v).close() && new Distance(x + DX[d], y + DY[d], u, v).close()) {
          final Distance dist = new Distance(x, y, u, v);
          if (best == null || dist.compareTo(best) < 0) {
            best = dist;
            bx = x;
            by = y;
            if (mRotated) {
              result = mVertical ? v : u;
            }
          }
        }
      }
    }
    if (best == null) {
      throw new IllegalStateException();
    }
    mPrevX = bx;
    mPrevY = by;
    mX = 2 * bx - mX;
    mY = 2 * by - mY;
    return Z.valueOf(result);
  }
}
