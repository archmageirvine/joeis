package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * Counts symmetric square matrices of integer squares with a prescribed row sum.
 * @author Gregory Morse
 */
public class SymmetricSquareMatrixMarginSequence extends AbstractSequence {

  /** Symmetry imposed on the matrix. */
  public enum Symmetry {
    /** Reflection in the main diagonal. */
    MAIN_DIAGONAL,
    /** Reflection in both diagonals. */
    BOTH_DIAGONALS,
    /** Rotation through 90 degrees. */
    QUARTER_TURN
  }

  private final int mMargin;
  private final boolean mPaired;
  private final int[] mSquareWeights;
  private final int[] mWeights;
  private final int[] mLoopWeights;
  private final int[] mSquares;
  private final int[] mValues;
  private final Map<List<Integer>, Z> mMemo = new HashMap<>();
  private int mN;

  /**
   * Construct the sequence.
   * @param offset side length of the first term
   * @param margin sum of each row
   * @param symmetry matrix symmetry
   */
  public SymmetricSquareMatrixMarginSequence(final int offset, final int margin, final Symmetry symmetry) {
    super(offset);
    mN = offset - 1;
    mMargin = margin;
    mPaired = symmetry != Symmetry.MAIN_DIAGONAL;
    mSquareWeights = new int[margin + 1];
    mSquareWeights[0] = 1;
    for (int k = 1; k <= margin / k; ++k) {
      mSquareWeights[k * k] = 1;
    }
    mSquares = IntStream.rangeClosed(1, margin).filter(k -> mSquareWeights[k] != 0).toArray();
    if (mPaired) {
      // Reversed pairs of rows have a block of the form (a,b;b,a).
      mWeights = new int[margin + 1];
      for (int i = 0; i <= margin; ++i) {
        if (mSquareWeights[i] != 0) {
          for (int j = 0; j <= margin - i; ++j) {
            mWeights[i + j] += mSquareWeights[j];
          }
        }
      }
      mValues = IntStream.rangeClosed(1, margin).filter(k -> mWeights[k] != 0).toArray();
    } else {
      mWeights = mSquareWeights;
      mValues = mSquares;
    }
    if (symmetry == Symmetry.QUARTER_TURN) {
      // A paired vertex's own four cells are a single rotation orbit.
      mLoopWeights = new int[margin + 1];
      for (int k = 0; k <= margin / 2; ++k) {
        mLoopWeights[2 * k] = mSquareWeights[k];
      }
    } else {
      mLoopWeights = mWeights;
    }
  }

  private Z count(final int[] remaining) {
    final List<Integer> key = new ArrayList<>();
    int row = 0;
    for (int c = 1; c < remaining.length; ++c) {
      if (remaining[c] > 0) {
        key.add(c);
        key.add(remaining[c]);
        row = c;
      }
    }
    if (row == 0) {
      return Z.ONE;
    }
    final Z previous = mMemo.get(key);
    if (previous != null) {
      return previous;
    }
    // Choose a fixed vertex from the largest nonzero residual class.
    // Residual-zero vertices can contribute only zero in the remaining block.
    --remaining[row];
    final Z total = reduce(row, row, remaining, new int[mMargin + 1], false);
    ++remaining[row];
    mMemo.put(key, total);
    return total;
  }

  private Z reduce(final int budget, final int upper, final int[] remaining, final int[] next, final boolean middle) {
    int capacity = upper;
    while (capacity > 0 && remaining[capacity] == 0) {
      --capacity;
    }
    if (capacity == 0) {
      final int diagonal = (middle ? mSquareWeights : mLoopWeights)[budget];
      return diagonal == 0 ? Z.ZERO : count(next).multiply(diagonal);
    }
    return assign(budget, capacity, remaining[capacity], 0, remaining, next, middle);
  }

  private Z assign(final int budget, final int c, final int copies, final int index,
                   final int[] remaining, final int[] next, final boolean middle) {
    final int[] values = middle ? mSquares : mValues;
    final int cost = middle ? 2 : 1;
    if (copies == 0 || index == values.length || values[index] > Math.min(c, budget / cost)) {
      next[c] += copies;
      final Z result = reduce(budget, c - 1, remaining, next, middle);
      next[c] -= copies;
      return result;
    }
    final int v = values[index];
    final int unit = cost * v;
    final int choices = middle ? 1 : mWeights[v];
    Z sum = Z.ZERO;
    Z multiplicity = Z.ONE;
    // The column labels distinguish the choices inside a residual class.
    for (int k = 0; k <= Math.min(copies, budget / unit); ++k) {
      next[c - v] += k;
      final Z q = assign(budget - k * unit, c, copies - k, index + 1, remaining, next, middle);
      next[c - v] -= k;
      if (!q.isZero()) {
        sum = sum.add(q.multiply(Binomial.binomial(copies, k)).multiply(multiplicity));
      }
      if (choices != 1) {
        multiplicity = multiplicity.multiply(choices);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    ++mN;
    final int[] remaining = new int[mMargin + 1];
    remaining[mMargin] = mPaired ? mN / 2 : mN;
    if (mPaired && (mN & 1) != 0) {
      // An odd middle row receives two copies of each paired contribution.
      return reduce(mMargin, mMargin, remaining, new int[mMargin + 1], true);
    }
    return count(remaining);
  }
}
