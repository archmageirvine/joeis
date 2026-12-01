package irvine.oeis;

import java.util.Arrays;

import irvine.math.MemoryFunction2;
import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts binary rectangles under a given king-neighbor rule.
 * @author Gregory Morse
 */
public class KingNeighborTable extends UpperLeftTriangle {

  private final Directions mDirections;
  private final boolean mEqual;
  private final int[] mCounts;
  private final int mAllowed;

  private final MemoryFunction2<Integer, MemorySequence> mStrips = new MemoryFunction2<>() {
    @Override
    protected MemorySequence compute(final Integer directions, final Integer width) {
      return MemorySequence.cachedSequence(new KingNeighborArray(width, Directions.values()[directions], mEqual, mCounts));
    }
  };

  /**
   * Construct the array with dimensions starting at 1.
   * @param directions neighbor directions
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param counts allowed neighbor counts
   */
  public KingNeighborTable(final Directions directions, final boolean equal, final int... counts) {
    super(1);
    mDirections = directions;
    mEqual = equal;
    mCounts = counts.clone();
    int allowed = 0;
    for (final int count : counts) {
      allowed |= 1 << count;
    }
    mAllowed = allowed;
    hasRAM(true);
  }

  // Use native integers for the small counts and promote only on overflow.
  private static final class Layer {
    private final long[] mSmall;
    private Z[] mLarge;

    private Layer(final int size) {
      mSmall = new long[size];
    }

    private void clear() {
      Arrays.fill(mSmall, 0);
      if (mLarge != null) {
        Arrays.fill(mLarge, null);
      }
    }

    private Z large(final int index) {
      return mLarge == null ? null : mLarge[index];
    }

    private Z get(final int index) {
      final Z large = large(index);
      return large == null ? Z.valueOf(mSmall[index]) : large;
    }

    private boolean empty(final int index) {
      return mSmall[index] == 0 && large(index) == null;
    }

    private void add(final int index, final Layer source, final int from) {
      final long sum = mSmall[index] + source.mSmall[from];
      if (sum >= 0 && large(index) == null && source.large(from) == null) {
        mSmall[index] = sum;
      } else {
        if (mLarge == null) {
          mLarge = new Z[mSmall.length];
        }
        mLarge[index] = get(index).add(source.get(from));
      }
    }
  }

  private boolean accepts(final int bits, final int window, final int center) {
    final boolean one = ((bits & center) != 0) == mEqual;
    final int count = Integer.bitCount((one ? bits : ~bits) & window);
    return (mAllowed & (1 << count)) != 0;
  }

  private static int window(final int rows, final int width, final Directions directions, final int pos, final int row, final int col) {
    int mask = 0;
    for (int dr = -1; dr <= 1; ++dr) {
      for (int dc = -1; dc <= 1; ++dc) {
        final int r = row + dr;
        final int c = col + dc;
        if (r >= 0 && r < rows && c >= 0 && c < width && directions.includes(dr, dc)) {
          mask |= 1 << (pos - r * width - c);
        }
      }
    }
    return mask;
  }

  // Keep the most recent bits. As soon as a cell has all of its neighbors,
  // check it before forgetting bits no further neighbor test can see.
  Z count(final int rows, final int width, final Directions directions) {
    final int frontier = 2 * width + 2;
    final int size = 1 << (frontier - 1);
    if (frontier >= Integer.SIZE - 1) {
      throw new UnsupportedOperationException("Frontier exceeds array indexing range");
    }
    Layer layer = new Layer(size);
    Layer next = new Layer(size);
    layer.mSmall[0] = 1; // Upper left entry is fixed at zero.
    int oldSize = 1;
    final int area = rows * width;
    for (int pos = 1; pos < area; ++pos) {
      final int row = pos / width;
      final int col = pos % width;
      final boolean checkLeft = row > 0 && col > 0;
      final boolean checkRight = row > 0 && col == width - 1;
      final int left = checkLeft ? window(rows, width, directions, pos, row - 1, col - 1) : 0;
      final int right = checkRight ? window(rows, width, directions, pos, row - 1, col) : 0;
      final int newSize = 1 << (Math.min(pos + 1, frontier) - 1);
      final int mask = 2 * newSize - 1;
      next.clear();
      boolean found = false;
      for (int state = 0; state < oldSize; ++state) {
        if (!layer.empty(state)) {
          for (int b = 0; b < 2; ++b) {
            final int bits = (state << 1) | b;
            if ((!checkLeft || accepts(bits, left, 1 << (width + 1)))
                && (!checkRight || accepts(bits, right, 1 << width))) {
              final int s = bits & mask;
              next.add(Math.min(s, s ^ mask), layer, state);
              found = true;
            }
          }
        }
      }
      if (!found) {
        return Z.ZERO;
      }
      final Layer old = layer;
      layer = next;
      next = old;
      oldSize = newSize;
    }
    final int[] bottom = new int[width];
    for (int col = 0; col < width; ++col) {
      bottom[col] = window(rows, width, directions, area - 1, rows - 1, col);
    }
    Z total = Z.ZERO;
    for (int state = 0; state < oldSize; ++state) {
      if (!layer.empty(state)) {
        boolean valid = true;
        for (int col = 0; col < width && valid; ++col) {
          valid = accepts(state, bottom[col], 1 << (width - 1 - col));
        }
        if (valid) {
          total = total.add(layer.get(state));
        }
      }
    }
    return total;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int rows = Math.max(n, k);
    final Directions directions = n < k ? mDirections.transpose() : mDirections;
    if (width <= 7) {
      return mStrips.get(directions.ordinal(), width).a(rows - 1);
    }
    return count(rows, width, directions);
  }
}
