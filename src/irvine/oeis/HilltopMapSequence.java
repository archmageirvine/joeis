package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * Counts hilltop maps of strips via distance domination.
 * @author Gregory Morse
 */
public class HilltopMapSequence extends Sequence1 {

  private final int mWidth;
  private final int mRadius;
  private final Directions mDirections;
  private final long mRowMask;
  private final Map<Integer, Map<Long, Integer>> mCovers = new HashMap<>();
  private Map<Long, Z> mCore;
  private int mN;

  /**
   * Construct the counts for a fixed strip and values from 0 to radius.
   * @param width strip width
   * @param radius distance bound
   * @param dirs neighbor directions
   */
  protected HilltopMapSequence(final int width, final int radius, final Directions dirs) {
    if (width < 1 || radius < 0) {
      throw new IllegalArgumentException();
    }
    if (width >= Integer.SIZE - 1 || width * (2L * radius + 1) >= Long.SIZE) {
      throw new UnsupportedOperationException();
    }
    mWidth = width;
    mRadius = radius;
    mDirections = dirs;
    mRowMask = (1L << width) - 1;
  }

  private long[] neighbors(final int first, final int last) {
    final long[] edges = new long[(2 * mRadius + 1) * mWidth];
    for (int y = first; y <= last; ++y) {
      for (int x = 0; x < mWidth; ++x) {
        long mask = 0;
        for (int i = Math.max(first, y - 1); i <= Math.min(last, y + 1); ++i) {
          for (int j = Math.max(0, x - 1); j <= Math.min(mWidth - 1, x + 1); ++j) {
            if (mDirections.includes(i - y, j - x)) {
              mask |= 1L << (i * mWidth + j);
            }
          }
        }
        edges[y * mWidth + x] = mask;
      }
    }
    return edges;
  }

  private long ball(final long[] edges, final int start) {
    long visited = 1L << start;
    long frontier = visited;
    for (int d = 0; d < mRadius && frontier != 0; ++d) {
      long next = 0;
      while (frontier != 0) {
        final int cell = Long.numberOfTrailingZeros(frontier);
        next |= edges[cell];
        frontier &= frontier - 1;
      }
      frontier = next & ~visited;
      visited |= frontier;
    }
    return visited;
  }

  private Map<Long, Integer> rowChoices(final int above, final int below) {
    final long[] edges = neighbors(mRadius - above, mRadius + below);
    final long[] ball = new long[mWidth];
    for (int col = 0; col < mWidth; ++col) {
      ball[col] = ball(edges, mRadius * mWidth + col);
    }
    // Equal unions still represent different selected subsets of this row.
    final long[] covers = new long[1 << mWidth];
    final Map<Long, Integer> weights = new HashMap<>();
    weights.put(0L, 1);
    for (int mask = 1; mask < covers.length; ++mask) {
      final int col = Integer.numberOfTrailingZeros(mask);
      covers[mask] = covers[mask & (mask - 1)] | ball[col];
      weights.merge(covers[mask], 1, Integer::sum);
    }
    return weights;
  }

  private Map<Long, Z> advance(final Map<Long, Z> from, final int above, final int below, final boolean required) {
    final Map<Long, Integer> covers = mCovers.computeIfAbsent(above * (mRadius + 1) + below, k -> rowChoices(above, below));
    final Map<Long, Z> to = new HashMap<>();
    for (final Map.Entry<Long, Z> prev : from.entrySet()) {
      final long covered = prev.getKey();
      final Z count = prev.getValue();
      for (final Map.Entry<Long, Integer> choice : covers.entrySet()) {
        final long union = covered | choice.getKey();
        if (!required || (union & mRowMask) == mRowMask) {
          final int mult = choice.getValue();
          to.merge(union >>> mWidth, mult == 1 ? count : count.multiply(mult), Z::add);
        }
      }
    }
    return to;
  }

  @Override
  public Z next() {
    ++mN;
    if (mRadius == 0) {
      return Z.ONE;
    }
    Map<Long, Z> counts;
    if (mN < 2 * mRadius) {
      counts = Map.of(0L, Z.ONE);
      for (int row = 0; row < mN; ++row) {
        counts = advance(counts, Math.min(mRadius, row), Math.min(mRadius, mN - row - 1), row >= mRadius);
      }
    } else {
      // The top r rows have fixed geometry; only the last r rows
      // depend on the bottom boundary. Reuse the growing interior.
      if (mCore == null) {
        mCore = Map.of(0L, Z.ONE);
        for (int row = 0; row < mRadius; ++row) {
          mCore = advance(mCore, row, mRadius, false);
        }
      } else {
        mCore = advance(mCore, mRadius, mRadius, true);
      }
      counts = mCore;
      for (int below = mRadius - 1; below >= 0; --below) {
        counts = advance(counts, mRadius, below, true);
      }
    }
    final long need = ((1L << (Math.min(mN, mRadius) * mWidth)) - 1) << (Math.max(0, mRadius - mN) * mWidth);
    Z total = Z.ZERO;
    for (final Map.Entry<Long, Z> state : counts.entrySet()) {
      if ((state.getKey() & need) == need) {
        total = total.add(state.getValue());
      }
    }
    return total;
  }
}
