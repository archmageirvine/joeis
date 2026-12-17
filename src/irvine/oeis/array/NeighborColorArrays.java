package irvine.oeis.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Rectangular arrays with specified neighbor colors, read by antidiagonals.
 * @author Gregory Morse
 */
public class NeighborColorArrays extends UpperLeftTriangle {

  /** Allowed neighbor directions. */
  public enum Moves {
    /** Horizontal and vertical. */
    ORTHOGONAL,
    /** Horizontal and antidiagonal. */
    SLANTED,
    /** Horizontal, vertical and antidiagonal. */
    TRIANGULAR,
    /** Horizontal and both diagonals. */
    HORIZONTAL_DIAGONALS,
    /** All eight directions. */
    KING
  }

  /** Required colors relative to a cell. */
  public enum Rule {
    /** Complement. */
    COMPLEMENT,
    /** Cyclic successor. */
    SUCCESSOR,
    /** Both cyclic successor and predecessor. */
    BOTH
  }

  private final int mColors;
  private final Moves mMoves;
  private final Rule mRule;
  private final boolean mProper;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array.
   * @param colors number of colors
   * @param moves neighbor directions
   * @param rule required colors
   * @param proper forbid equal neighbors
   */
  public NeighborColorArrays(final int colors, final Moves moves, final Rule rule, final boolean proper) {
    super(1, 1, 1, -1);
    hasRAM(true);
    mColors = colors;
    mMoves = moves;
    mRule = rule;
    mProper = proper;
  }

  private int supplied(final int color, final int neighbor) {
    if (mRule == Rule.COMPLEMENT) {
      return color + neighbor == mColors - 1 ? 1 : 0;
    }
    if ((color + 1) % mColors == neighbor) {
      return 1;
    }
    return (neighbor + 1) % mColors == color ? 2 : 0;
  }

  private final class Strip {
    private final List<Z> mValues = new ArrayList<>();
    private final Sequence mSequence;

    private Strip(final int width, final boolean transpose) {
      final boolean h = !transpose || (mMoves != Moves.SLANTED && mMoves != Moves.HORIZONTAL_DIAGONALS);
      final boolean v = transpose || (mMoves != Moves.SLANTED && mMoves != Moves.HORIZONTAL_DIAGONALS);
      final boolean diagonal = mMoves == Moves.HORIZONTAL_DIAGONALS || mMoves == Moves.KING;
      if (!diagonal && !mProper && mRule != Rule.BOTH) {
        mSequence = new NeighborColorings(width, mColors, h, v, mMoves != Moves.ORTHOGONAL, mRule != Rule.COMPLEMENT);
      } else {
        mSequence = new Frontier(width, h, v, diagonal);
      }
    }

    private Z count(final int n) {
      while (mValues.size() < n) {
        mValues.add(mSequence.next());
      }
      return mValues.get(n - 1);
    }
  }

  // Pack each frontier cell in four bits: two for its color and two
  // for the colors it still needs. Keep an extra cell for northwest edges.
  private final class Frontier extends Sequence1 {
    private final int mWidth;
    private final boolean mHorizontal;
    private final boolean mVertical;
    private final boolean mDiagonal;
    private final long mMask;
    private Map<Long, Z> mCounts = new HashMap<>();
    private boolean mFirst = true;

    private Frontier(final int width, final boolean h, final boolean v, final boolean diagonal) {
      if (mColors > 4 || width + (diagonal ? 1 : 0) > 16) {
        throw new UnsupportedOperationException();
      }
      mWidth = width;
      mHorizontal = h;
      mVertical = v;
      mDiagonal = diagonal;
      mMask = -1L >>> (64 - 4 * (width + (diagonal ? 1 : 0)));
      mCounts.put(0L, Z.ONE);
    }

    private void cell(final int col) {
      int neighbors = mHorizontal && col > 0 ? 1 : 0;
      if (!mFirst) {
        if (mVertical) {
          neighbors |= 1 << (mWidth - 1);
        }
        if (mMoves != Moves.ORTHOGONAL && col + 1 < mWidth) {
          neighbors |= 1 << (mWidth - 2);
        }
        if (mDiagonal && col > 0) {
          neighbors |= 1 << mWidth;
        }
      }
      final int oldest = 4 * (mWidth - (mDiagonal ? 0 : 1));
      final int limit = mFirst && col == 0 && mRule != Rule.COMPLEMENT ? 1 : mColors;
      final Map<Long, Z> next = new HashMap<>();
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        for (int c = 0; c < limit; ++c) {
          int need = mRule == Rule.BOTH ? 3 : 1;
          long s = e.getKey();
          boolean valid = true;
          for (int mask = neighbors; mask != 0; mask &= mask - 1) {
            final int shift = 4 * Integer.numberOfTrailingZeros(mask);
            final int other = (int) (s >>> (shift + 2)) & 3;
            if (mProper && other == c) {
              valid = false;
              break;
            }
            need &= ~supplied(c, other);
            s &= ~((long) supplied(other, c) << shift);
          }
          if (valid && ((s >>> oldest) & 3) == 0) {
            next.merge(((s << 4) & mMask) | (4L * c + need), e.getValue(), Z::add);
          }
        }
      }
      mCounts = next;
    }

    @Override
    public Z next() {
      for (int col = 0; col < mWidth; ++col) {
        cell(col);
      }
      mFirst = false;
      Z sum = Z.ZERO;
      for (final Map.Entry<Long, Z> e : mCounts.entrySet()) {
        if ((e.getKey() & 0x3333333333333333L) == 0) {
          sum = sum.add(e.getValue());
        }
      }
      return sum;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final boolean transpose = k > n && (mMoves == Moves.SLANTED || mMoves == Moves.HORIZONTAL_DIAGONALS);
    return mStrips.computeIfAbsent(transpose ? -width : width, w -> new Strip(width, transpose)).count(Math.max(n, k));
  }
}
