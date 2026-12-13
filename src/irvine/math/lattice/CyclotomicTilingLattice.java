package irvine.math.lattice;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tile graph with four integral coordinates and a bounded spatial cache.
 * @author Gregory Morse
 */
abstract class CyclotomicTilingLattice extends AbstractLattice {

  // Projection scale. Each rounded basis component has an error < 1 / UNIT.
  protected static final long UNIT = 1000000000;
  private static final int SIDE = 24;
  private static final long BLOCK_WIDTH = SIDE * UNIT;
  private static final int CACHE_SIZE = 1536;

  private final long[] mSteps;
  private final int mDirections;
  private final Map<Long, Block> mBlocks = new LinkedHashMap<>(16, 0.75f, true);
  private long mPoint;
  private int mMask = -1;

  CyclotomicTilingLattice(final long[] steps, final int directions) {
    mSteps = steps;
    mDirections = directions;
  }

  protected static int coeff(final long point, final int k) {
    return (short) (point >>> (16 * k));
  }

  protected static long pack(final int a, final int b, final int c, final int d) {
    if ((short) a != a || (short) b != b || (short) c != c || (short) d != d) {
      throw new ArithmeticException("Tiling coordinate overflow");
    }
    return ((long) d << 48) | ((c & 0xFFFFL) << 32) | ((b & 0xFFFFL) << 16) | (a & 0xFFFFL);
  }

  protected static long plus(final long a, final long b) {
    return pack(coeff(a, 0) + coeff(b, 0), coeff(a, 1) + coeff(b, 1), coeff(a, 2) + coeff(b, 2), coeff(a, 3) + coeff(b, 3));
  }

  protected abstract long real(long point);
  protected abstract long imag(long point);

  // The uninflated seed must contain a disk of radius at least 1/2.
  protected abstract void build(Block block, long bound);

  protected final class Block {
    private final long mX;
    private final long mY;
    private final Map<Long, Integer> mEdges = new HashMap<>();

    private Block(final long x, final long y) {
      mX = x;
      mY = y;
    }

    private void mark(final long a, final int d) {
      final long x = real(a) - mX;
      final long y = imag(a) - mY;
      if (x >= 0 && x < BLOCK_WIDTH && y >= 0 && y < BLOCK_WIDTH) {
        mEdges.merge(a, 1 << d, (u, v) -> u | v);
      }
    }

    void join(final long a, final long b) {
      int d = 0;
      while (plus(a, mSteps[d]) != b) {
        ++d;
      }
      mark(a, d);
      mark(b, mDirections * (d / mDirections) + (d + mDirections / 2) % mDirections);
    }

    boolean intersects(final long a, final long b, final long c, final long d) {
      // The projection error per coordinate is < 4*32768/UNIT.
      // A one-unit margin keeps culling conservative. Edge identities are exact.
      final long x0 = real(a) - mX;
      final long x1 = real(b) - mX;
      final long x2 = real(c) - mX;
      final long x3 = real(d) - mX;
      if (Math.min(Math.min(x0, x1), Math.min(x2, x3)) > BLOCK_WIDTH + UNIT
          || Math.max(Math.max(x0, x1), Math.max(x2, x3)) < -UNIT) {
        return false;
      }
      final long y0 = imag(a) - mY;
      final long y1 = imag(b) - mY;
      final long y2 = imag(c) - mY;
      final long y3 = imag(d) - mY;
      return Math.min(Math.min(y0, y1), Math.min(y2, y3)) <= BLOCK_WIDTH + UNIT
          && Math.max(Math.max(y0, y1), Math.max(y2, y3)) >= -UNIT;
    }
  }

  private int mask(final long point) {
    if (mMask < 0 || point != mPoint) {
      final long x = Math.floorDiv(real(point), BLOCK_WIDTH);
      final long y = Math.floorDiv(imag(point), BLOCK_WIDTH);
      final long key = (x << 32) | (y & 0xFFFFFFFFL);
      Block block = mBlocks.get(key);
      if (block == null) {
        if (mBlocks.size() >= CACHE_SIZE) {
          mBlocks.remove(mBlocks.keySet().iterator().next());
        }
        block = new Block(x * BLOCK_WIDTH, y * BLOCK_WIDTH);
        final long bound = 3 * (Math.max(Math.max(Math.abs(x), Math.abs(x + 1)), Math.max(Math.abs(y), Math.abs(y + 1))) * SIDE + 1);
        build(block, bound);
        mBlocks.put(key, block);
      }
      mMask = block.mEdges.getOrDefault(point, 0);
      mPoint = point;
    }
    return mMask;
  }

  @Override
  public long origin() {
    return 0;
  }

  @Override
  public int dimension() {
    return 4;
  }

  @Override
  public long ordinate(final long point, final int ordinate) {
    return coeff(point, ordinate);
  }

  @Override
  public long toPoint(final long... coordinates) {
    return pack(Math.toIntExact(coordinates[0]), Math.toIntExact(coordinates[1]), Math.toIntExact(coordinates[2]), Math.toIntExact(coordinates[3]));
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
    return plus(point, mSteps[Integer.numberOfTrailingZeros(mask)]);
  }

  @Override
  public long distanceBound(final long point) {
    return Math.max(0, (Math.max(Math.abs(real(point)), Math.abs(imag(point))) - UNIT) / (2 * UNIT));
  }
}
