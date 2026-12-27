package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Spanning-tree counts for the Cartesian product of a cycle and a path.
 * @author Gregory Morse
 */
public class CylindricalSpanningTrees extends Sequence1 {

  private final int mSize;
  private Z[] mPrevious;
  private Z[] mCurrent;
  private long mLength = 0;

  /**
   * Choose the fixed circumference.
   * @param size number of vertices in the cycle
   */
  protected CylindricalSpanningTrees(final int size) {
    mSize = size;
    mPrevious = new Z[size];
    Arrays.fill(mPrevious, Z.ZERO);
    mCurrent = mPrevious.clone();
    mCurrent[0] = Z.ONE;
  }

  private Z determinant() {
    final Z[][] a = new Z[mSize][mSize];
    for (int i = 0; i < mSize; ++i) {
      for (int j = 0; j < mSize; ++j) {
        a[i][j] = mCurrent[(j - i + mSize) % mSize];
      }
    }
    // Fraction-free elimination. Positive definiteness gives nonzero leading minors.
    Z previous = Z.ONE;
    for (int k = 0; k < mSize - 1; ++k) {
      final Z pivot = a[k][k];
      for (int i = k + 1; i < mSize; ++i) {
        for (int j = k + 1; j < mSize; ++j) {
          a[i][j] = pivot.multiply(a[i][j]).subtract(a[i][k].multiply(a[k][j])).divide(previous);
        }
      }
      previous = pivot;
    }
    return a[mSize - 1][mSize - 1];
  }

  @Override
  public Z next() {
    ++mLength;
    // Apply U_{n-1}(I+L/2) to the cycle Laplacian L. Its zero-mode
    // eigenvalue is n, and the product of nonzero eigenvalues of L is size^2.
    final Z det = determinant();
    final Z[] next = new Z[mSize];
    for (int j = 0; j < mSize; ++j) {
      next[j] = mCurrent[j].multiply(4)
        .subtract(mCurrent[(j + 1) % mSize])
        .subtract(mCurrent[(j + mSize - 1) % mSize])
        .subtract(mPrevious[j]);
    }
    mPrevious = mCurrent;
    mCurrent = next;
    return det.multiply(mSize).divide(mLength);
  }
}
