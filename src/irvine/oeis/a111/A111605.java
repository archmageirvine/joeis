package irvine.oeis.a111;

import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a109.A109626;

/**
 * A111605 Determinant of the upper left n X n elements of the array T(n, m) in A109626.
 * @author Gregory Morse
 */
public class A111605 extends Sequence1 {
  private final A109626 mArray = new A109626();
  private final int mStart;
  private int mN = 0;

  /** Construct the sequence. */
  public A111605() {
    this(1);
  }

  /**
   * Choose the first row and column of the subarray.
   * @param start starting index in the array
   */
  protected A111605(final int start) {
    mStart = start;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final DefaultMatrix<Q> matrix = new DefaultMatrix<>(n, n, Q.ZERO);
    for (int i = 0; i < n; ++i) {
      for (int j = 0; j < n; ++j) {
        matrix.set(i, j, new Q(mArray.matrixElement(mStart + i, mStart + j)));
      }
    }
    return new MatrixField<>(n, Rationals.SINGLETON).det(matrix).toZ();
  }
}
