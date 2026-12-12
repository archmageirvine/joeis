package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.array.DynamicIntArray;

/**
 * Counts binary strips with specified numbers of neighbors.
 * Only neighbors inside the strip are counted.
 * @author Gregory Morse
 */
public class KingNeighborArray extends Sequence1 {

  /** Available directions for the neighbor constraint. */
  public enum Directions {
    /** Horizontal, vertical and both diagonal directions. */
    KING,
    /** Horizontal, vertical and main diagonal directions. */
    VERTICAL_DIAGONAL,
    /** Horizontal, vertical and antidiagonal directions. */
    VERTICAL_ANTIDIAGONAL,
    /** Horizontal and both diagonal directions. */
    DIAGONAL_ANTIDIAGONAL,
    /** Vertical and both diagonal directions. */
    VERTICAL_BOTH_DIAGONALS,
    /** Horizontal and vertical directions. */
    VERTICAL,
    /** Horizontal and antidiagonal directions. */
    HORIZONTAL_ANTIDIAGONAL,
    /** Vertical and antidiagonal directions. */
    VERTICAL_ONLY_ANTIDIAGONAL,
    /** Both diagonal directions; no horizontal or vertical edges. */
    BOTH_DIAGONALS;

    Directions transpose() {
      switch (this) {
        case DIAGONAL_ANTIDIAGONAL:
          return VERTICAL_BOTH_DIAGONALS;
        case VERTICAL_BOTH_DIAGONALS:
          return DIAGONAL_ANTIDIAGONAL;
        case HORIZONTAL_ANTIDIAGONAL:
          return VERTICAL_ONLY_ANTIDIAGONAL;
        case VERTICAL_ONLY_ANTIDIAGONAL:
          return HORIZONTAL_ANTIDIAGONAL;
        default:
          return this;
      }
    }

    boolean includes(final int dr, final int dc) {
      if (this == BOTH_DIAGONALS) {
        return dr != 0 && dc != 0;
      }
      if (dr == 0) {
        return dc != 0 && this != VERTICAL_BOTH_DIAGONALS && this != VERTICAL_ONLY_ANTIDIAGONAL;
      }
      if (dc == 0) {
        return this != DIAGONAL_ANTIDIAGONAL && this != HORIZONTAL_ANTIDIAGONAL;
      }
      return this != VERTICAL && (dr == dc
        ? this != VERTICAL_ANTIDIAGONAL && this != HORIZONTAL_ANTIDIAGONAL && this != VERTICAL_ONLY_ANTIDIAGONAL
        : this != VERTICAL_DIAGONAL);
    }
  }

  private final int mWidth;
  private final int mMask;
  private final int mAllowed;
  private final boolean mEqual;
  private final boolean mOnesOnly;
  private final int[] mUp;
  private final int[] mAcross;
  private final int[] mDown;
  private final int[][] mFollowers;
  private final boolean[] mBottom;
  private Z[] mRows;
  private Z mFirst;

  /**
   * Construct the counting sequence for a fixed strip width, with upper left entry zero.
   * @param width strip width
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param allowed allowed numbers of matching neighbors
   */
  protected KingNeighborArray(final int width, final boolean equal, final int... allowed) {
    this(width, Directions.KING, equal, allowed);
  }

  /**
   * Construct the counting sequence for a fixed strip and a subset of king moves, with upper left entry zero.
   * @param width strip width
   * @param directions directions between consecutive rows
   * @param equal count equal neighbors if true, unequal neighbors otherwise
   * @param allowed allowed numbers of matching neighbors
   */
  protected KingNeighborArray(final int width, final Directions directions, final boolean equal, final int... allowed) {
    this(width, directions, equal, false, allowed);
  }

  /**
   * Construct the counting sequence for a fixed strip with a neighbor constraint only on 1s.
   * @param width strip width
   * @param directions allowed neighbor directions
   * @param allowed allowed numbers of neighboring 1s
   */
  protected KingNeighborArray(final int width, final Directions directions, final int... allowed) {
    this(width, directions, true, true, allowed);
  }

  private KingNeighborArray(final int width, final Directions directions, final boolean equal, final boolean onesOnly, final int... allowed) {
    if (width < 1 || width > 15) {
      throw new IllegalArgumentException("Invalid strip width: " + width);
    }
    mWidth = width;
    mMask = (1 << width) - 1;
    mEqual = equal;
    mOnesOnly = onesOnly;
    int mask = 0;
    for (final int count : allowed) {
      mask |= 1 << count;
    }
    mAllowed = mask;
    mFollowers = new int[1 << (2 * width - (mOnesOnly ? 0 : 1))][];
    mBottom = new boolean[mFollowers.length];
    mUp = new int[width];
    mAcross = new int[width];
    mDown = new int[width];
    for (int c = 0; c < width; ++c) {
      final int cell = 1 << c;
      final int left = cell >>> 1;
      final int right = (cell << 1) & mMask;
      mAcross[c] = directions.includes(0, 1) ? left | right : 0;
      mUp[c] = (directions.includes(-1, -1) ? left : 0)
        | (directions.includes(-1, 0) ? cell : 0)
        | (directions.includes(-1, 1) ? right : 0);
      mDown[c] = (directions.includes(1, -1) ? left : 0)
        | (directions.includes(1, 0) ? cell : 0)
        | (directions.includes(1, 1) ? right : 0);
    }
  }

  private static void add(final Z[] terms, final int i, final Z z) {
    terms[i] = terms[i] == null ? z : terms[i].add(z);
  }

  private int equal(final int row, final int mask, final boolean one) {
    return row < 0 ? 0 : Integer.bitCount((one ? row : ~row) & mask);
  }

  private boolean accepts(final int above, final int row, final int below, final int col) {
    final boolean cell = (row & (1 << col)) != 0;
    if (mOnesOnly && !cell) {
      return true;
    }
    final boolean one = cell == mEqual;
    final int count = equal(above, mUp[col], one) + equal(row, mAcross[col], one) + equal(below, mDown[col], one);
    return (mAllowed & (1 << count)) != 0;
  }

  private boolean bottom(final int above, final int row) {
    for (int c = 0; c < mWidth; ++c) {
      if (!accepts(above, row, -1, c)) {
        return false;
      }
    }
    return true;
  }

  // Complementing every bit preserves all equal and unequal neighbor counts.
  private int state(final int row, final int below) {
    final int pair = (row << mWidth) | below;
    return mOnesOnly ? pair : Math.min(pair, pair ^ ((mFollowers.length << 1) - 1));
  }

  // When the next row reaches column c, the window at c - 1 is complete.
  private int extend(final DynamicIntArray list, final int len, final int above, final int row, final int below, final int c) {
    if (c == mWidth) {
      if (accepts(above, row, below, c - 1)) {
        list.set(len, state(row, below));
        return len + 1;
      }
      return len;
    }
    int size = len;
    for (int b = 0; b < 2; ++b) {
      final int next = below | (b << c);
      if (c == 0 || accepts(above, row, next, c - 1)) {
        size = extend(list, size, above, row, next, c + 1);
      }
    }
    return size;
  }

  private void initialize() {
    mRows = new Z[mFollowers.length];
    mFirst = Z.ZERO;
    final DynamicIntArray work = new DynamicIntArray();
    for (int row = 0; row <= mMask; row += mOnesOnly ? 1 : 2) {
      if (bottom(-1, row)) {
        mFirst = mFirst.add(1);
      }
      final int len = extend(work, 0, -1, row, 0, 0);
      for (int j = 0; j < len; ++j) {
        add(mRows, work.get(j), Z.ONE);
      }
    }
  }

  @Override
  public Z next() {
    if (mRows == null) {
      initialize();
      return mFirst;
    }
    final Z[] next = new Z[mRows.length];
    final DynamicIntArray work = new DynamicIntArray();
    Z total = Z.ZERO;
    for (int k = 0; k < mRows.length; ++k) {
      final Z count = mRows[k];
      if (count != null) {
        if (mFollowers[k] == null) {
          final int above = k >>> mWidth;
          final int row = k & mMask;
          mBottom[k] = bottom(above, row);
          final int len = extend(work, 0, above, row, 0, 0);
          final int[] followers = new int[len];
          for (int j = 0; j < len; ++j) {
            followers[j] = work.get(j);
          }
          mFollowers[k] = followers;
        }
        if (mBottom[k]) {
          total = total.add(count);
        }
        for (final int j : mFollowers[k]) {
          add(next, j, count);
        }
      }
    }
    mRows = next;
    return total;
  }
}
