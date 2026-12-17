package irvine.oeis;

import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count distinct occupancy grids resulting from simultaneous moves on a strip.
 * @author Gregory Morse
 */
public class GridOccupancies extends Sequence1 {

  /** Allowed moves, combined by bitwise union. */
  protected static final int HORIZONTAL = 1;
  /** Vertical moves. */
  protected static final int VERTICAL = 2;
  /** Diagonal moves. */
  protected static final int DIAGONAL = 4;
  /** Antidiagonal moves. */
  protected static final int ANTIDIAGONAL = 8;
  /** All eight neighboring squares. */
  protected static final int KING = HORIZONTAL | VERTICAL | DIAGONAL | ANTIDIAGONAL;
  /** Allow a piece to stay put. */
  protected static final int STAY = 16;

  private final int mWidth;
  private final int mMax;
  private final boolean mEven;
  private final int[] mNeighbors;
  private int mN;
  private final int mColoring;
  private final Frontier mFirst = new Frontier();
  private final Frontier mSecond = new Frontier();

  /**
   * Construct the sequence.
   * @param width strip width
   * @param moves allowed moves
   * @param max maximum occupancy
   * @param even require even occupancy
   */
  protected GridOccupancies(final int width, final int moves, final int max, final boolean even) {
    if (width < 1 || width > 14) {
      throw new IllegalArgumentException();
    }
    // Orthogonal moves switch checkerboard colors. Moves with no vertical
    // step switch column parity; those with no horizontal step switch row parity.
    mColoring = (moves & STAY) != 0 ? 0 : (moves & VERTICAL) == 0 ? 1 : (moves & HORIZONTAL) == 0 ? 2 : (moves & (DIAGONAL | ANTIDIAGONAL)) == 0 ? 3 : 0;
    mWidth = width;
    mMax = max;
    mEven = even;
    mNeighbors = new int[width];
    for (int k = 0; k < width; ++k) {
      for (int i = -1; i <= 1; ++i) {
        for (int j = -1; j <= 1; ++j) {
          final int direction = i == 0 ? (j == 0 ? STAY : HORIZONTAL) : (j == 0 ? VERTICAL : i == j ? DIAGONAL : ANTIDIAGONAL);
          if (k + j >= 0 && k + j < width && (moves & direction) != 0) {
            mNeighbors[k] |= 1 << (width + 1 + i * width + j);
          }
        }
      }
    }
  }

  private Map<BitSet, Z> advance(final Map<BitSet, Z> counts, final int neighbors, final int high, final int shift) {
    final HashMap<BitSet, Z> next = new HashMap<>();
    for (final Map.Entry<BitSet, Z> e : counts.entrySet()) {
      // Group all possible unused source masks by the occupancy of the next cell.
      // Thus even when several moves give the same grid, it is counted only once.
      final BitSet[] groups = new BitSet[mMax + 1];
      final BitSet masks = e.getKey();
      for (int b = masks.nextSetBit(0); b >= 0; b = masks.nextSetBit(b + 1)) {
        final int available = b | high;
        final int choices = available & neighbors;
        for (int s = choices; ; s = (s - 1) & choices) {
          final int used = Integer.bitCount(s);
          final int rest = available ^ s;
          // The oldest source cannot reach any subsequent target.
          if ((rest & shift) == 0 && used <= mMax && (!mEven || (used & 1) == 0)) {
            if (groups[used] == null) {
              groups[used] = new BitSet();
            }
            groups[used].set(rest >>> shift);
          }
          if (s == 0) {
            break;
          }
        }
      }
      for (final BitSet group : groups) {
        if (group != null) {
          next.merge(group, e.getValue(), Z::add);
        }
      }
    }
    return next;
  }

  // One bit per source of the chosen color, in row-major order.
  private int sources(final int k, final int color) {
    if (mColoring == 0) {
      return (1 << (2 * mWidth + 3)) - 1;
    }
    int mask = 0;
    for (int j = 0; j <= 2 * mWidth + 2; ++j) {
      final int cell = k + j - mWidth - 1;
      final int parity = (Math.floorMod(cell, mWidth) & mColoring & 1) ^ (Math.floorDiv(cell, mWidth) & (mColoring >> 1));
      if (parity == color) {
        mask |= 1 << j;
      }
    }
    return mask;
  }

  private static int compress(final int bits, final int mask) {
    int result = 0;
    for (int m = mask, bit = 1; m != 0; m &= m - 1, bit <<= 1) {
      if ((bits & Integer.lowestOneBit(m)) != 0) {
        result |= bit;
      }
    }
    return result;
  }

  private final class Frontier {
    private int mPosition;
    private Map<BitSet, Z> mPrefix;

    private Map<BitSet, Z> step(final Map<BitSet, Z> counts, final int k, final int color, final boolean add) {
      final int mask = sources(k, color);
      final int high = add ? compress(1 << (2 * mWidth + 2), mask) : 0;
      return advance(counts, compress(mNeighbors[k % mWidth], mask), high, mask & 1);
    }

    private Z count(final int size, final int color) {
      if (mPrefix == null) {
        final BitSet start = new BitSet();
        start.set(compress(((1 << Math.min(size, mWidth + 1)) - 1) << (mWidth + 1), sources(0, color)));
        mPrefix = Map.of(start, Z.ONE);
      }
      while (mPosition + mWidth + 1 < size) {
        mPrefix = step(mPrefix, mPosition, color, true);
        ++mPosition;
      }
      Map<BitSet, Z> counts = mPrefix;
      for (int k = mPosition; k < size; ++k) {
        counts = step(counts, k, color, false);
      }
      if (size <= mWidth) {
        mPrefix = null;
      }
      final BitSet empty = new BitSet();
      empty.set(0);
      return counts.getOrDefault(empty, Z.ZERO);
    }
  }

  @Override
  public Z next() {
    final int size = ++mN * mWidth;
    // Each destination can receive pieces of only one color.
    final Z first = mFirst.count(size, 0);
    return mColoring == 0 ? first : first.multiply(mSecond.count(size, 1));
  }
}
