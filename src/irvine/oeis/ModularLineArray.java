package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts digit arrays with prescribed modular tests on their rows and columns.
 * @author Gregory Morse
 */
public class ModularLineArray extends UpperLeftTriangle {

  private static final class Residue {
    private final int mModulus;
    private final int mTarget;
    private final boolean mEqual;

    private Residue(final int modulus, final int target, final boolean equal) {
      if (modulus < 1 || target < 0 || target >= modulus) {
        throw new IllegalArgumentException("Invalid residue test");
      }
      mModulus = modulus;
      mTarget = target;
      mEqual = equal;
    }

    private boolean accepts(final int residue) {
      return (residue == mTarget) == mEqual;
    }
  }

  private final int mAlphabet;
  private final int mBase;
  private final Residue mRows;
  private final Residue mColumns;
  private final Map<Integer, Strip> mForward = new HashMap<>();
  private final Map<Integer, Strip> mTranspose = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of digits starting with zero
   * @param base positional base
   * @param rowMod row modulus
   * @param rowResidue required or excluded row residue
   * @param rowEqual whether the row residue is required
   * @param colMod column modulus
   * @param colResidue required or excluded column residue
   * @param colEqual whether the column residue is required
   */
  public ModularLineArray(final int offset, final int row, final int col, final int alphabet, final int base,
                          final int rowMod, final int rowResidue, final boolean rowEqual,
                          final int colMod, final int colResidue, final boolean colEqual) {
    super(offset, row, col, -1);
    mAlphabet = alphabet;
    mBase = base;
    mRows = new Residue(rowMod, rowResidue, rowEqual);
    mColumns = new Residue(colMod, colResidue, colEqual);
    hasRAM(true);
  }

  private static void addCount(final Z[] vector, final int k, final Z count) {
    vector[k] = vector[k] == null ? count : vector[k].add(count);
  }

  private int[][] transitions(final int modulus) {
    final int[][] t = new int[modulus][mAlphabet];
    for (int r = 0; r < modulus; ++r) {
      for (int d = 0; d < mAlphabet; ++d) {
        t[r][d] = (int) (((long) mBase * r + d) % modulus);
      }
    }
    return t;
  }

  private final class Strip extends MemorySequence {
    private final Residue mRowRule;
    private final int mRowModulus;
    private final int mColModulus;
    private final int[][] mRowNext;
    private final int[][] mColNext;
    private final int[] mPlace;
    private final boolean[] mFinished;
    private Z[] mProfile;

    private Strip(final int width, final Residue rowRule, final Residue colRule) {
      super(1);
      mRowRule = rowRule;
      mRowModulus = rowRule.mModulus;
      mColModulus = colRule.mModulus;
      mRowNext = transitions(mRowModulus);
      mColNext = transitions(mColModulus);
      mPlace = new int[width];
      int size = 1;
      for (int c = 0; c < width; ++c) {
        mPlace[c] = size;
        size = Math.multiplyExact(size, mColModulus);
      }
      mProfile = new Z[size];
      mProfile[0] = Z.ONE;
      mFinished = new boolean[size];
      for (int state = 0; state < size; ++state) {
        boolean ok = true;
        int k = state;
        for (int c = 0; c < width && ok; ++c, k /= mColModulus) {
          ok = colRule.accepts(k % mColModulus);
        }
        mFinished[state] = ok;
      }
    }

    @Override
    protected Z computeNext() {
      // Include the partial residue of this row only while filling it.
      final int states = Math.multiplyExact(mProfile.length, mRowModulus);
      Z[] current = new Z[states];
      for (int k = 0; k < mProfile.length; ++k) {
        current[k * mRowModulus] = mProfile[k];
      }
      for (int c = 0; c < mPlace.length; ++c) {
        final int place = mPlace[c];
        final boolean last = c == mPlace.length - 1;
        final Z[] next = new Z[last ? mProfile.length : states];
        for (int i = 0; i < states; ++i) {
          if (current[i] != null) {
            final int columnState = i / mRowModulus;
            final int columnResidue = columnState / place % mColModulus;
            final int rowResidue = i % mRowModulus;
            for (int d = 0; d < mAlphabet; ++d) {
              final int r = mRowNext[rowResidue][d];
              if (!last || mRowRule.accepts(r)) {
                final int k = columnState + (mColNext[columnResidue][d] - columnResidue) * place;
                addCount(next, last ? k : k * mRowModulus + r, current[i]);
              }
            }
          }
        }
        current = next;
      }
      mProfile = current;
      Z sum = Z.ZERO;
      for (int k = 0; k < current.length; ++k) {
        if (mFinished[k] && current[k] != null) {
          sum = sum.add(current[k]);
        }
      }
      return sum;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final double forward = k * Math.log(mColumns.mModulus) + Math.log(mRows.mModulus);
    final double reverse = n * Math.log(mRows.mModulus) + Math.log(mColumns.mModulus);
    if (forward <= reverse) {
      return mForward.computeIfAbsent(k, w -> new Strip(w, mRows, mColumns)).a(n);
    }
    return mTranspose.computeIfAbsent(n, w -> new Strip(w, mColumns, mRows)).a(k);
  }
}
