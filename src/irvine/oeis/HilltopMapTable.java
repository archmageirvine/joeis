package irvine.oeis;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts hilltop maps of positive rectangles read by antidiagonals.
 * @author Gregory Morse
 */
public class HilltopMapTable extends UpperLeftTriangle {

  private static BitSet ball(final int width, final int radius, final Directions dirs,
                             final BitSet board, final int location) {
    final BitSet visited = new BitSet();
    visited.set(location);
    BitSet frontier = (BitSet) visited.clone();
    for (int d = 0; d < radius && !frontier.isEmpty(); ++d) {
      final BitSet next = new BitSet();
      for (int k = frontier.nextSetBit(0); k >= 0; k = frontier.nextSetBit(k + 1)) {
        final int y = k / width;
        final int x = k % width;
        for (int i = Math.max(0, y - 1); i <= y + 1; ++i) {
          for (int j = Math.max(0, x - 1); j <= Math.min(width - 1, x + 1); ++j) {
            if (dirs.includes(i - y, j - x) && board.get(i * width + j)) {
              next.set(i * width + j);
            }
          }
        }
      }
      next.andNot(visited);
      visited.or(next);
      frontier = next;
    }
    return visited;
  }

  private static Z mask(final BitSet bits) {
    Z result = Z.ZERO;
    for (int k = bits.nextSetBit(0); k >= 0; k = bits.nextSetBit(k + 1)) {
      result = result.setBit(k);
    }
    return result;
  }

  private static final class WideStrip {
    private final int mWidth;
    private final int mRadius;
    private final Directions mDirs;
    private final Map<Integer, Map<Z, Z>> mRows = new HashMap<>();

    private WideStrip(final int width, final int radius, final Directions dirs) {
      mWidth = width;
      mRadius = radius;
      mDirs = dirs;
    }

    private Map<Z, Z> choices(final int above, final int below) {
      final BitSet board = new BitSet();
      board.set((mRadius - above) * mWidth, (mRadius + below + 1) * mWidth);
      Map<Z, Z> masks = Map.of(Z.ZERO, Z.ONE);
      // Aggregate equal coverage masks before adding the next site.
      for (int col = 0; col < mWidth; ++col) {
        final Z ball = mask(ball(mWidth, mRadius, mDirs, board, mRadius * mWidth + col));
        final Map<Z, Z> next = new HashMap<>(masks);
        for (final Map.Entry<Z, Z> prev : masks.entrySet()) {
          next.merge(prev.getKey().or(ball), prev.getValue(), Z::add);
        }
        masks = next;
      }
      return masks;
    }

    private Z rectangle(final int height) {
      final Z rowMask = Z.ONE.shiftLeft(mWidth).subtract(1);
      Map<Z, Z> current = Map.of(Z.ZERO, Z.ONE);
      for (int row = 0; row < height; ++row) {
        final int top = Math.min(row, mRadius);
        final int bottom = Math.min(height - 1 - row, mRadius);
        final Map<Z, Z> covers = mRows.computeIfAbsent(top * (mRadius + 1) + bottom, k -> choices(top, bottom));
        final Map<Z, Z> next = new HashMap<>();
        for (final Map.Entry<Z, Z> from : current.entrySet()) {
          for (final Map.Entry<Z, Z> to : covers.entrySet()) {
            final Z union = from.getKey().or(to.getKey());
            if (row < mRadius || union.and(rowMask).equals(rowMask)) {
              next.merge(union.shiftRight(mWidth), from.getValue().multiply(to.getValue()), Z::add);
            }
          }
        }
        current = next;
      }
      final Z need = Z.ONE.shiftLeft((long) Math.min(height, mRadius) * mWidth).subtract(1)
        .shiftLeft((long) Math.max(0, mRadius - height) * mWidth);
      Z total = Z.ZERO;
      for (final Map.Entry<Z, Z> state : current.entrySet()) {
        if (state.getKey().and(need).equals(need)) {
          total = total.add(state.getValue());
        }
      }
      return total;
    }
  }

  private static final class Coverage {
    private final long mFirst;
    private final long mRest;
    private final int mWeight;

    private Coverage(final long first, final long rest, final int weight) {
      mFirst = first;
      mRest = rest;
      mWeight = weight;
    }
  }

  private static Coverage[] diagonalChoices(final int n, final int radius, final int row) {
    final BitSet board = new BitSet();
    for (int j = Math.max(0, row - radius); j <= Math.min(2 * n - 2, row + radius); ++j) {
      final int base = (j - row + radius) * n;
      board.set(base + Math.max(0, j - n + 1), base + Math.min(n, j + 1));
    }
    Map<Z, Integer> weights = Map.of(Z.ZERO, 1);
    for (int col = Math.max(0, row - n + 1); col <= Math.min(n - 1, row); ++col) {
      final Z reach = mask(ball(n, radius, Directions.VERTICAL, board, radius * n + col));
      final Map<Z, Integer> next = new HashMap<>(weights);
      for (final Map.Entry<Z, Integer> old : weights.entrySet()) {
        next.merge(old.getKey().or(reach), old.getValue(), Integer::sum);
      }
      weights = next;
    }
    final long rowMask = (1L << n) - 1;
    final Coverage[] result = new Coverage[weights.size()];
    int k = 0;
    for (final Map.Entry<Z, Integer> next : weights.entrySet()) {
      final Z shape = next.getKey();
      result[k++] = new Coverage(shape.longValue() & rowMask, shape.shiftRight(n).longValue(), next.getValue());
    }
    return result;
  }

  static Z countDiagonal(final int n, final int radius) {
    // (row, col) -> (row+col, row) takes horizontal and antidiagonal
    // adjacency to orthogonal adjacency on a diamond of row lengths 1..n..1.
    final long[] need = new long[2 * n - 1];
    for (int j = 0; j < need.length; ++j) {
      need[j] = (1L << Math.min(n, j + 1)) - (1L << Math.max(0, j - n + 1));
    }
    Map<Long, Z> current = Map.of(0L, Z.ONE);
    for (int row = 0; row < need.length; ++row) {
      final Coverage[] options = diagonalChoices(n, radius, row);
      final long required = row >= radius ? need[row - radius] : 0;
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> old : current.entrySet()) {
        final long bits = old.getKey();
        final Z count = old.getValue();
        for (final Coverage option : options) {
          if (((bits | option.mFirst) & required) == required) {
            final Z contribution = option.mWeight == 1 ? count : count.multiply(option.mWeight);
            next.merge((bits >>> n) | option.mRest, contribution, Z::add);
          }
        }
      }
      current = next;
    }
    long end = 0;
    for (int j = Math.max(0, need.length - radius); j < need.length; ++j) {
      end |= need[j] << ((j - need.length + radius) * n);
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> state : current.entrySet()) {
      if ((state.getKey() & end) == end) {
        total = total.add(state.getValue());
      }
    }
    return total;
  }

  private final int mRadius;
  private final Directions mDirs;
  private final MemoryFunction2<Integer, MemorySequence> mStrips = new MemoryFunction2<>() {
    @Override
    protected MemorySequence compute(final Integer directions, final Integer width) {
      return MemorySequence.cachedSequence(new HilltopMapSequence(width, mRadius, Directions.values()[directions]));
    }
  };

  /**
   * Construct the rectangle table with both dimensions starting at one.
   * @param radius largest color
   * @param dirs neighbor directions
   */
  protected HilltopMapTable(final int radius, final Directions dirs) {
    super(1);
    mRadius = radius;
    mDirs = dirs;
    hasRAM(true);
  }

  private static boolean fits(final int width, final int radius) {
    return width < Integer.SIZE - 1 && width * (2L * radius + 1) < Long.SIZE;
  }

  private static boolean diagonal(final int n, final int radius, final Directions dirs) {
    return n >= 7 && n < Integer.SIZE - 1 && radius > 0 && 2L * n * radius < Long.SIZE
      && (dirs == Directions.HORIZONTAL_ANTIDIAGONAL || dirs == Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }

  /**
   * Count distinct hilltop maps of a rectangle.
   * @param rows number of rows
   * @param cols number of columns
   * @param radius largest color
   * @param dirs neighbor directions
   * @return the number of images
   */
  public static Z count(final int rows, final int cols, final int radius, final Directions dirs) {
    if (rows < cols) {
      return count(cols, rows, radius, dirs.transpose());
    }
    if (rows == cols && diagonal(rows, radius, dirs)) {
      return countDiagonal(rows, radius);
    }
    if (fits(cols, radius)) {
      return new HilltopMapSequence(cols, radius, dirs).skip(rows - 1L).next();
    }
    return countWide(rows, cols, radius, dirs);
  }

  static Z countWide(final int rows, final int cols, final int radius, final Directions dirs) {
    return new WideStrip(cols, radius, dirs).rectangle(rows);
  }

  @Override
  public Z matrixElement(final int rows, final int cols) {
    if (rows == cols && diagonal(rows, mRadius, mDirs)) {
      return countDiagonal(rows, mRadius);
    }
    final int width = Math.min(rows, cols);
    final int length = Math.max(rows, cols);
    final Directions dirs = rows < cols ? mDirs.transpose() : mDirs;
    if (fits(width, mRadius)) {
      return mStrips.get(dirs.ordinal(), width).a(length - 1);
    }
    return countWide(length, width, mRadius, dirs);
  }
}
