package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Counts positions in the concatenation of the runs 1,2,...,c(k+1)-c(k).
 * @author Gregory Morse
 */
public class NaturalInterspersion extends AbstractSequence {
  /** Three ways of reading the same runs. */
  public enum Mode {
    /** Natural fractal sequence, read in position order. */
    FRACTAL,
    /** Natural interspersion, by downward antidiagonals. */
    ARRAY,
    /** One-based positions in the antidiagonal reading, in value order. */
    INVERSE
  }

  private final Sequence mStarts;
  private final Mode mMode;
  private final List<Z> mBlocks = new ArrayList<>();
  private final List<Integer> mRowState = new ArrayList<>();
  private int mDiagonal = 1;
  private int mRow = 1;
  private int mBlock = 0;
  private Z mPosition = Z.ZERO;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param starts strictly increasing block starts, with first term 1
   * @param mode way to read the runs
   */
  public NaturalInterspersion(final int offset, final Sequence starts, final Mode mode) {
    super(offset);
    mStarts = starts;
    mMode = mode;
  }

  private Z start(final int block) {
    while (mBlocks.size() <= block) {
      final Z value = mStarts.next();
      final int k = mBlocks.size();
      if (k == 0 ? !Z.ONE.equals(value) : value.compareTo(mBlocks.get(k - 1)) <= 0) {
        throw new IllegalArgumentException("Invalid block start " + value);
      }
      mBlocks.add(value);
    }
    return mBlocks.get(block);
  }

  private int rowState(final int row) {
    while (mRowState.size() <= row) {
      mRowState.add(0);
    }
    return mRowState.get(row);
  }

  private Z interspersion() {
    int block = rowState(mRow);
    final long shift = mRow - 1L;
    Z value = start(block).add(shift);
    // Row r has one occurrence in each block of length at least r.
    while (value.compareTo(start(block + 1)) >= 0) {
      value = start(++block).add(shift);
    }
    mRowState.set(mRow, block + 1);
    if (mRow == mDiagonal) {
      mRow = 1;
      ++mDiagonal;
    } else {
      ++mRow;
    }
    return value;
  }

  @Override
  public Z next() {
    if (mMode == Mode.ARRAY) {
      return interspersion();
    }
    mPosition = mPosition.add(1);
    while (mPosition.compareTo(start(mBlock + 1)) >= 0) {
      ++mBlock;
    }
    final Z row = mPosition.subtract(start(mBlock)).add(1);
    if (mMode == Mode.FRACTAL) {
      return row;
    }
    final int r = row.intValueExact();
    final int column = rowState(r) + 1;
    mRowState.set(r, column);
    final long diagonal = (long) r + column - 2;
    return Z.valueOf(diagonal).multiply(diagonal + 1).divide2().add(row);
  }
}
