package irvine.oeis.a193;

import irvine.math.api.Matrix;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixRing;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a184.A184187;

/**
 * A193402 The Matula-G\u00f6bel numbers of the rooted trees such that 2 is an eigenvalue of the Laplacian matrix.
 * @author Gregory Morse
 */
public class A193402 extends FilterNumberSequence {

  /**
   * Test whether 2 is a Laplacian eigenvalue.
   * @param n Matula-Goebel number
   * @return true if the shifted Laplacian is singular
   */
  public static boolean hasTwo(final long n) {
    final Matrix<Z> m = A184187.matrix(n, A184187.Type.LAPLACIAN);
    for (int k = 0; k < m.rows(); ++k) {
      m.set(k, k, m.get(k, k).subtract(2));
    }
    return new MatrixRing<>(m.rows(), IntegerField.SINGLETON).det(m).isZero();
  }

  /** Construct the sequence. */
  public A193402() {
    super(1, 1, A193402::hasTwo);
  }
}
