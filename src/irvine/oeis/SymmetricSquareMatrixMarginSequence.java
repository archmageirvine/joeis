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
    QUARTER_TURN,
    /** Reflection in the main diagonal and rotation through 90 degrees. */
    DIHEDRAL
  }

  private final int mMargin;
  private final boolean mPaired;
  private final boolean mDihedral;
  private final int[] mSquareWeights;
  private final int[] mWeights;
  private final int[] mLoopWeights;
  private final int[] mSquares;
  private final int[] mValues;
  private final int[] mMaxWeight;
  private final Map<Object, Z> mMemo = new HashMap<>();
  private final Z[][] mPairs;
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
    mDihedral = symmetry == Symmetry.DIHEDRAL;
    mSquareWeights = new int[margin + 1];
    mSquareWeights[0] = 1;
    for (int k = 1; k <= margin / k; ++k) {
      mSquareWeights[k * k] = 1;
    }
    mSquares = IntStream.rangeClosed(1, margin).filter(k -> mSquareWeights[k] != 0).toArray();
    if (mPaired) {
      // Reversed pairs of rows have a block of the form (a,b;b,a).
      mWeights = new int[margin + 1];
      if (mDihedral) {
        // Transposition and a quarter turn also give a horizontal reflection.
        // Both entries incident to a reversed pair now equal the same square.
        for (int k = 0; k <= margin / 2; ++k) {
          mWeights[2 * k] = mSquareWeights[k];
        }
      } else {
        for (int i = 0; i <= margin; ++i) {
          if (mSquareWeights[i] != 0) {
            for (int j = 0; j <= margin - i; ++j) {
              mWeights[i + j] += mSquareWeights[j];
            }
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
    mMaxWeight = new int[margin + 1];
    for (int k = 1; k <= margin; ++k) {
      mMaxWeight[k] = mWeights[k] == 0 ? mMaxWeight[k - 1] : k;
    }
    mPairs = margin < 64 ? new Z[margin + 1][margin + 1] : null;
  }

  private Z pair(final int a, final int b) {
    Z result = mPairs[a][b];
    if (result == null) {
      int sum = 0;
      for (int w = 0; w <= a; ++w) {
        sum += mWeights[w] * mLoopWeights[a - w] * mLoopWeights[b - w];
      }
      result = Z.valueOf(sum);
      mPairs[a][b] = result;
    }
    return result;
  }

  private Z one(final int[] remaining) {
    // At margin one there is either one diagonal unit or one incident unit.
    Z result = mLoopWeights[1] == 0 ? Z.ZERO : count(remaining).multiply(mLoopWeights[1]);
    for (int c = 1; c <= mMargin; ++c) {
      final int labels = remaining[c];
      if (labels != 0) {
        --remaining[c];
        ++remaining[c - 1];
        result = result.add(count(remaining).multiply((long) labels * mWeights[1]));
        --remaining[c - 1];
        ++remaining[c];
      }
    }
    return result;
  }

  private Z units(final int[] remaining, final int first, final int budget) {
    if (budget == 0) {
      return count(remaining);
    }
    Z result = Z.ZERO;
    for (int c = first; c <= mMargin; ++c) {
      final int labels = remaining[c];
      for (int k = 1; k <= Math.min(labels, budget); ++k) {
        remaining[c] -= k;
        remaining[c - 1] += k;
        final Z value = units(remaining, c + 1, budget - k);
        remaining[c - 1] -= k;
        remaining[c] += k;
        if (!value.isZero()) {
          result = result.add(value.multiply(Binomial.binomial(labels, k)));
        }
      }
    }
    return result;
  }

  private Object key(final int[] remaining, final int first) {
    if (mMargin < 64) {
      long key = 0;
      int used = 0;
      for (int c = first; c <= mMargin; ++c) {
        used += remaining[c];
        if (used > 10) {
          break;
        }
        for (int k = 0; k < remaining[c]; ++k) {
          key = (key << 6) | c;
        }
      }
      if (used <= 10) {
        return key;
      }
    }
    final List<Integer> key = new ArrayList<>();
    for (int c = first; c < remaining.length; ++c) {
      if (remaining[c] > 0) {
        key.add(c);
        key.add(remaining[c]);
      }
    }
    return key;
  }

  private Z count(final int[] remaining) {
    if (mDihedral) {
      for (int c = 1; c <= mMargin; c += 2) {
        if (remaining[c] != 0) {
          return Z.ZERO;
        }
      }
    }
    int row = 1;
    while (row <= mMargin && remaining[row] == 0) {
      ++row;
    }
    if (row > mMargin) {
      return Z.ONE;
    }
    final Object key = key(remaining, row);
    if (key instanceof Long) {
      final long packed = (Long) key;
      if (packed < 64) {
        return Z.valueOf(mLoopWeights[row]);
      }
      if (packed < 4096) {
        return pair(row, (int) (packed & 63));
      }
    }
    final Z previous = mMemo.get(key);
    if (previous != null) {
      return previous;
    }
    if (!mPaired) {
      // The largest residual cannot exceed the sum of available square weights.
      long maximum = 0;
      int largest = row;
      for (int c = row; c <= mMargin; ++c) {
        if (remaining[c] != 0) {
          maximum += (long) remaining[c] * mMaxWeight[c];
          largest = c;
        }
      }
      if (largest > maximum) {
        mMemo.put(key, Z.ZERO);
        return Z.ZERO;
      }
    }
    // Choose a fixed vertex from the smallest nonzero residual class.
    // Residual-zero vertices can contribute only zero in the remaining block.
    --remaining[row];
    final Z total;
    if (row == 1) {
      total = one(remaining);
    } else if (!mPaired && row <= 3) {
      // Only weights zero and one fit in this row, including its diagonal.
      total = units(remaining, 1, row).add(units(remaining, 1, row - 1));
    } else {
      total = reduce(row, mMargin, remaining, new int[mMargin + 1], false);
    }
    ++remaining[row];
    mMemo.put(key, total);
    return total;
  }

  private Z reduce(final int budget, final int upper, final int[] remaining, final int[] next, final boolean middle) {
    if (budget == 0) {
      // The unassigned entries are all zero, so their original margins remain.
      for (int c = 1; c <= upper; ++c) {
        next[c] += remaining[c];
      }
      final Z value = count(next);
      for (int c = 1; c <= upper; ++c) {
        next[c] -= remaining[c];
      }
      return value;
    }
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
