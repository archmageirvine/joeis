package irvine.math.lattice;

import java.util.BitSet;

/**
 * Edge graphs of the chair and half-hex substitution tilings.
 * @author Gregory Morse
 */
public class SubstitutionTilingLattice extends SquareLattice {

  // Oriented tiles incident to the root, in order around each tile.
  // P is contained, tile for tile, in the subdivision of 2^period P.
  private static final int[][] CHAIR_EDGE = {
    {-1, 1, 0, 1, 0, 0, 1, 0, 1, -1, -1, -1},
    {0, 2, 1, 2, 1, 1, 2, 1, 2, 0, 0, 0},
  };
  private static final int[][] CHAIR_CORNER = {
    {-2, 0, -2, 1, -1, 1, -1, 2, 0, 2, 0, 0},
    {0, -2, -1, -2, -1, -1, -2, -1, -2, 0, 0, 0},
    {0, 2, 1, 2, 1, 1, 2, 1, 2, 0, 0, 0},
    {2, 0, 2, -1, 1, -1, 1, -2, 0, -2, 0, 0},
  };
  private static final int[][] HALF_HEX = {
    {-2, -2, -3, -1, -2, 0, 0, 0},
    {-2, -2, 0, -2, 1, -1, 0, 0},
    {-2, 2, 0, 2, 1, 1, 0, 0},
    {0, 0, -2, 0, -3, 1, -2, 2},
    {0, 0, 1, -1, 3, -1, 4, 0},
    {0, 0, 1, 1, 3, 1, 4, 0},
  };
  private static final long[] CHAIR_STEPS = {1, Y1, -1, -Y1};
  private static final long[] HEX_STEPS = {2, 1 + Y1, -1 + Y1, -2, -1 - Y1, 1 - Y1};
  private static final int CORNER = 4;
  private static final int MARGIN = 4;

  /** Substitution and choice of root. */
  public enum Tiling {
    /** Midpoint root in the chair tiling. */
    CHAIR_MIDPOINT,
    /** Corner root in the chair tiling. */
    CHAIR_VERTEX,
    /** Half-hex tiling. */
    HALF_HEX
  }

  private final int[][] mSeed;
  private final long[] mSteps;
  private final int mPeriod;
  private final boolean mChair;
  private int mRadius;
  private int mWidth;
  private BitSet[] mEdges;

  /**
   * Construct the tiling rooted at the origin.
   * @param tiling choice of tiling and root
   */
  public SubstitutionTilingLattice(final Tiling tiling) {
    mChair = tiling != Tiling.HALF_HEX;
    mSeed = tiling == Tiling.CHAIR_MIDPOINT ? CHAIR_EDGE : mChair ? CHAIR_CORNER : HALF_HEX;
    mSteps = mChair ? CHAIR_STEPS : HEX_STEPS;
    mPeriod = mChair ? 1 : 2;
  }

  private long interpolate(final long a, final long b, final int k) {
    return toPoint(x(a) + (x(b) - x(a)) / k, y(a) + (y(b) - y(a)) / k);
  }

  private void chair(final int level, final long[] tile) {
    final long a = tile[0];
    final long b = tile[1];
    final long c = tile[2];
    final long d = tile[3];
    final long e = tile[4];
    final long f = tile[5];
    final long bc = interpolate(b, c, 2);
    final long cd = interpolate(c, d, 2);
    final long ef = interpolate(e, f, 2);
    final long fa = interpolate(f, a, 2);
    final long ac = interpolate(a, c, 2);
    final long fc = interpolate(f, c, 2);
    final long ec = interpolate(e, c, 2);
    final long v = interpolate(ac, fc, 2);
    final long w = interpolate(fc, ec, 2);
    visit(level, b, bc, ac, v, fa, a);
    visit(level, ac, bc, c, cd, ec, fc);
    visit(level, fa, v, fc, w, ef, f);
    visit(level, ef, w, ec, cd, d, e);
  }

  private void halfHex(final int level, final long[] tile) {
    final long a = tile[0];
    final long b = tile[1];
    final long c = tile[2];
    final long d = tile[3];
    final long m = interpolate(a, d, 4);
    final long n = interpolate(d, a, 4);
    final long e = m + (interpolate(a, b, 2) - a);
    final long f = n + (interpolate(d, c, 2) - d);
    visit(level, a, m, e, b);
    visit(level, b, e, f, c);
    visit(level, m, e, f, n);
    visit(level, c, f, n, d);
  }

  private boolean outside(final long... tile) {
    long minX = Long.MAX_VALUE;
    long minY = Long.MAX_VALUE;
    long maxX = Long.MIN_VALUE;
    long maxY = Long.MIN_VALUE;
    for (final long point : tile) {
      minX = Math.min(minX, x(point));
      minY = Math.min(minY, y(point));
      maxX = Math.max(maxX, x(point));
      maxY = Math.max(maxY, y(point));
    }
    return minX > mRadius || maxX < -mRadius || minY > mRadius || maxY < -mRadius;
  }

  private void visit(final int level, final long... tile) {
    if (!outside(tile)) {
      if (level != 0) {
        if (mChair) {
          chair(level - 1, tile);
        } else {
          halfHex(level - 1, tile);
        }
      } else {
        for (int k = 0; k < tile.length; ++k) {
          final long point = tile[k];
          if (mChair) {
            mark(CORNER, point);
          }
          join(point, tile[(k + 1) % tile.length]);
        }
      }
    }
  }

  private int index(final long point) {
    return (int) (x(point) + mRadius + (y(point) + mRadius) * mWidth);
  }

  private void mark(final int direction, final long point) {
    if (Math.abs(x(point)) <= mRadius && Math.abs(y(point)) <= mRadius) {
      mEdges[direction].set(index(point));
    }
  }

  private void join(final long start, final long end) {
    final long dx = x(end) - x(start);
    final long dy = y(end) - y(start);
    final long length = mChair ? Math.abs(dx) + Math.abs(dy) : Math.max(Math.abs(dx) / 2, Math.abs(dy));
    final long step = (end - start) / length;
    int direction = 0;
    while (mSteps[direction] != step) {
      ++direction;
    }
    final int opposite = (direction + mSteps.length / 2) % mSteps.length;
    if (mChair) {
      // Split long sides at chair corners, which can be T-junctions.
      for (long u = start; u != end; u += step) {
        mark(direction, u);
        mark(opposite, u + step);
      }
    } else {
      final int band = (int) (length - 1) * mSteps.length;
      mark(band + direction, start);
      mark(band + opposite, end);
    }
  }

  private void ensure(final long point) {
    final long need = Math.max(Math.abs(x(point)), Math.abs(y(point))) + MARGIN;
    if (need > mRadius) {
      int radius = Math.max(16, mRadius);
      while (radius < need) {
        radius = Math.multiplyExact(radius, 2);
      }
      mRadius = radius;
      mWidth = 2 * radius + 1;
      final int size = Math.multiplyExact(mWidth, mWidth);
      mEdges = new BitSet[mChair ? CORNER + 1 : 2 * mSteps.length];
      for (int d = 0; d < mEdges.length; ++d) {
        mEdges[d] = new BitSet(size);
      }
      int level = 0;
      int scale = 1;
      // The unscaled seed covers [-1,1]^2. Its successive expansions agree there.
      while (scale <= radius) {
        level += mPeriod;
        scale <<= mPeriod;
      }
      for (final int[] tile : mSeed) {
        final long[] vertices = new long[tile.length / 2];
        for (int k = 0; k < vertices.length; ++k) {
          vertices[k] = toPoint((long) scale * tile[2 * k], (long) scale * tile[2 * k + 1]);
        }
        visit(level, vertices);
      }
    }
  }

  private int mask(final long point) {
    ensure(point);
    final int i = index(point);
    final int directions = mChair ? CORNER : mEdges.length;
    int mask = 0;
    for (int d = 0; d < directions; ++d) {
      if (mEdges[d].get(i)) {
        mask |= 1 << d;
      }
    }
    return mask;
  }

  @Override
  public int neighbourCount(final long point) {
    return Integer.bitCount(mask(point));
  }

  @Override
  public long neighbour(final long point, final int neighbourNumber) {
    int mask = mask(point);
    for (int k = 0; k < neighbourNumber; ++k) {
      mask &= mask - 1;
    }
    final int d = Integer.numberOfTrailingZeros(mask);
    final long step = mSteps[d % mSteps.length];
    if (mChair) {
      long u = point + step;
      while (!mEdges[CORNER].get(index(u))) {
        u += step;
      }
      return u;
    }
    return point + (1 + d / mSteps.length) * step;
  }

  @Override
  public long distanceBound(final long point) {
    return (Math.max(Math.abs(x(point)), Math.abs(y(point))) + MARGIN - 1) / MARGIN;
  }

  @Override
  public long norm(final long point) {
    return x(point) * x(point) + (mChair ? 1 : 3) * y(point) * y(point);
  }
}
