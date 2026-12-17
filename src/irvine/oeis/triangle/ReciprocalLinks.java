package irvine.oeis.triangle;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import irvine.math.z.Z;

/**
 * Rectangular grids with either isolated vertices or a prescribed local degree.
 * @author Gregory Morse
 */
public class ReciprocalLinks extends UpperLeftTriangle {

  /** Allowed forward directions in row-major order. */
  protected static final int HORIZONTAL = 1;
  /** Down and left. */
  protected static final int ANTIDIAGONAL = 2;
  /** Down. */
  protected static final int VERTICAL = 4;
  /** Down and right. */
  protected static final int DIAGONAL = 8;
  /** All eight neighbors. */
  protected static final int KING = 15;

  /** Local rule for nonisolated vertices. */
  protected enum Rule {
    /** One neighbor. */
    MATCHING,
    /** Two neighbors. */
    CYCLES,
    /** Two neighbors, disallowing triangles. */
    NO_TRIANGLES,
    /** Two neighbors, disallowing straight continuations. */
    TURNS
  }

  private final int mDirections;
  private final Rule mRule;

  /**
   * Construct the array.
   * @param directions allowed links
   * @param rule degree and restrictions
   */
  protected ReciprocalLinks(final int directions, final Rule rule) {
    super(1);
    mDirections = directions;
    mRule = rule;
  }

  private final class Sweep {
    private final int mWidth;
    private final int[] mAllowed;
    private final int[] mDistance;
    private Map<Long, Z> mCounts = Map.of(0L, Z.ONE);
    private int mHeight;

    private Sweep(final int width, final boolean transpose) {
      if (width < 1 || width > 20) {
        throw new IllegalArgumentException();
      }
      mWidth = width;
      final int directions = transpose && (mDirections & VERTICAL) == 0 ? mDirections ^ (HORIZONTAL | VERTICAL) : mDirections;
      mDistance = new int[] {1, width - 1, width, width + 1};
      mAllowed = new int[width];
      for (int j = 0; j < width; ++j) {
        mAllowed[j] = directions;
        if (j == 0) {
          mAllowed[j] &= ~ANTIDIAGONAL;
        }
        if (j == width - 1) {
          mAllowed[j] &= ~(HORIZONTAL | DIAGONAL);
        }
      }
    }

    // Three bits per pending vertex: 0 unused, 1 one edge, 2 complete,
    // 3..6 one edge and a forbidden outgoing direction. The current cell
    // has already been shifted out when a pending endpoint is updated.
    private long link(final long state, final int direction, final int ban) {
      final int shift = 3 * (mDistance[direction] - 1);
      final int old = (int) (state >>> shift) & 7;
      if (old == 2) {
        return -1;
      }
      final int code = old != 0 || mRule == Rule.MATCHING ? 2 : ban;
      return state ^ ((long) (old ^ code) << shift);
    }

    private int restriction(final int a, final int b) {
      if (mRule == Rule.TURNS) {
        return 3 + a;
      }
      if (mRule == Rule.NO_TRIANGLES) {
        // If both links leave this cell, forbid the edge between their ends.
        if (a == 0 && b >= 2) {
          return 3 + b - 1;
        }
        if (a > 0 && b == a + 1) {
          return 3;
        }
      }
      return 1;
    }

    private void advance(final int allowed) {
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        final long state = e.getKey() >>> 3;
        final int code = e.getKey().intValue() & 7;
        final Z count = e.getValue();
        if (code == 0 || code == 2) {
          next.merge(state, count, Z::add);
        }
        if (code != 2) {
          for (int a = 0; a < 4; ++a) {
            if ((allowed & (1 << a)) != 0 && code != 3 + a) {
              if (code != 0 || mRule == Rule.MATCHING) {
                final long single = link(state, a, mRule == Rule.TURNS ? 3 + a : 1);
                if (single >= 0) {
                  next.merge(single, count, Z::add);
                }
              } else {
                for (int b = a + 1; b < 4; ++b) {
                  if ((allowed & (1 << b)) != 0) {
                    final long first = link(state, a, restriction(a, b));
                    if (first >= 0) {
                      final long pair = link(first, b, mRule == Rule.TURNS ? 3 + b : 1);
                      if (pair >= 0) {
                        next.merge(pair, count, Z::add);
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      mCounts = next;
    }

    private Z count(final int height) {
      if (height < mHeight) {
        mCounts = Map.of(0L, Z.ONE);
        mHeight = 0;
      }
      while (mHeight < height) {
        for (int j = 0; j < mWidth; ++j) {
          advance(mAllowed[j]);
        }
        ++mHeight;
      }
      // Only grids with no links crossing the lower boundary are complete.
      return mCounts.get(0L);
    }
  }

  /**
   * Count strips of increasing length with a fixed transverse dimension.
   * @param width fixed dimension
   * @param transpose true for a fixed number of rows
   * @return counts by length
   */
  public Function<Long, Z> strip(final int width, final boolean transpose) {
    final Sweep sweep = new Sweep(width, transpose);
    return n -> sweep.count(n.intValue());
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return n == 0 || k == 0 ? Z.ONE : new Sweep(Math.min(n, k), n < k).count(Math.max(n, k));
  }
}
