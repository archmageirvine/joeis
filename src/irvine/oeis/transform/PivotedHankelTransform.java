package irvine.oeis.transform;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Leading Hankel determinants by fraction-free elimination with row and column pivoting.
 * @author Gregory Morse
 */
public class PivotedHankelTransform extends Sequence1 {
  private final Sequence mSource;
  private final List<Z> mMoments = new ArrayList<>();
  private Z[][] mMatrix = new Z[16][16];
  private int[] mRows = new int[16];
  private int[] mCols = new int[16];
  private int mSize;
  private int mRank;
  private boolean mNegate;

  /**
   * Construct the transform, starting at order one.
   * @param source first and subsequent moments
   */
  protected PivotedHankelTransform(final Sequence source) {
    mSource = source;
  }

  private void appendBorder() {
    final int last = mSize++;
    if (last == mRows.length) {
      final int capacity = Math.multiplyExact(last, 2);
      mRows = Arrays.copyOf(mRows, capacity);
      mCols = Arrays.copyOf(mCols, capacity);
      final Z[][] matrix = new Z[capacity][capacity];
      for (int i = 0; i < last; ++i) {
        System.arraycopy(mMatrix[i], 0, matrix[i], 0, last);
      }
      mMatrix = matrix;
    }
    while (mMoments.size() <= 2 * last) {
      mMoments.add(mSource.next());
    }
    mRows[last] = last;
    mCols[last] = last;
    for (int i = 0; i < mSize; ++i) {
      mMatrix[i][last] = mMoments.get(mRows[i] + last);
      mMatrix[last][i] = mMoments.get(last + mCols[i]);
    }
    for (int k = 0; k < mRank; ++k) {
      final Z pivot = mMatrix[k][k];
      final Z previous = k == 0 ? Z.ONE : mMatrix[k - 1][k - 1];
      // Apply the stored elimination steps to just the new row and column.
      for (int i = k + 1; i < mSize; ++i) {
        mMatrix[i][last] = mMatrix[i][last].multiply(pivot).subtract(mMatrix[i][k].multiply(mMatrix[k][last])).divide(previous);
      }
      for (int j = k + 1; j < last; ++j) {
        mMatrix[last][j] = mMatrix[last][j].multiply(pivot).subtract(mMatrix[last][k].multiply(mMatrix[k][j])).divide(previous);
      }
    }
  }

  private void pivot(final int i, final int j) {
    final int k = mRank;
    if (i != k) {
      final Z[] row = mMatrix[i];
      mMatrix[i] = mMatrix[k];
      mMatrix[k] = row;
      final int ri = mRows[i];
      mRows[i] = mRows[k];
      mRows[k] = ri;
      mNegate = !mNegate;
    }
    if (j != k) {
      for (int r = 0; r < mSize; ++r) {
        final Z value = mMatrix[r][j];
        mMatrix[r][j] = mMatrix[r][k];
        mMatrix[r][k] = value;
      }
      final int cj = mCols[j];
      mCols[j] = mCols[k];
      mCols[k] = cj;
      mNegate = !mNegate;
    }
    final Z p = mMatrix[k][k];
    final Z previous = k == 0 ? Z.ONE : mMatrix[k - 1][k - 1];
    for (int r = k + 1; r < mSize; ++r) {
      for (int c = k + 1; c < mSize; ++c) {
        mMatrix[r][c] = mMatrix[r][c].multiply(p).subtract(mMatrix[r][k].multiply(mMatrix[k][c])).divide(previous);
      }
    }
    ++mRank;
  }

  private boolean advance() {
    for (int i = mRank; i < mSize; ++i) {
      for (int j = mRank; j < mSize; ++j) {
        if (!mMatrix[i][j].isZero()) {
          pivot(i, j);
          return true;
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    appendBorder();
    while (mRank < mSize) {
      if (!advance()) {
        return Z.ZERO;
      }
    }
    final Z det = mMatrix[mSize - 1][mSize - 1];
    return mNegate ? det.negate() : det;
  }
}
