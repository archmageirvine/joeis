package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Fractalizations and interspersions obtained from an insertion sequence.
 * @author Gregory Morse
 */
public class InsertionFractalSequence extends Sequence1 {
  /** Three orderings of the triangular insertion rows. */
  public enum Mode {
    /** Concatenate the insertion permutations. */
    FRACTAL,
    /** Positions of each symbol, read by downward antidiagonals. */
    ARRAY,
    /** Inverse of the interspersion permutation. */
    INVERSE
  }

  private final Sequence mInsertions;
  private final Mode mMode;
  private final List<Integer> mOrder = new ArrayList<>();
  private int[] mPositions;
  private int mIndex;
  private long mStart;

  /**
   * Construct the sequence.
   * @param insertions 1-based insertion ranks p(n), with 1 &lt;= p(n) &lt;= n
   * @param mode ordering of the rows
   */
  public InsertionFractalSequence(final Sequence insertions, final Mode mode) {
    mInsertions = insertions;
    mMode = mode;
  }

  private void extend() {
    mStart += mOrder.size();
    final int n = mOrder.size() + 1;
    mOrder.add(mInsertions.next().intValueExact() - 1, n);
    if (mMode == Mode.ARRAY) {
      mPositions = new int[n];
      for (int k = 0; k < n; ++k) {
        mPositions[mOrder.get(k) - 1] = k + 1;
      }
    }
    mIndex = 0;
  }

  @Override
  public Z next() {
    if (mIndex == mOrder.size()) {
      extend();
    }
    if (mMode == Mode.ARRAY) {
      // The n-th antidiagonal is the inverse of the n-th insertion
      // permutation, on the same contiguous triangular block of indices.
      return Z.valueOf(mStart + mPositions[mIndex++]);
    }
    final int term = mOrder.get(mIndex++);
    return Z.valueOf(mMode == Mode.INVERSE ? mStart + term : term);
  }
}
