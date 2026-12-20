package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * Count real-diagonalizable square matrices over a finite alphabet of integers.
 * @author Gregory Morse
 */
public class RealDiagonalizableMatrices extends LambdaSequence {

  private static Z traceProduct(final Matrix<Z> a, final Matrix<Z> b) {
    Z sum = Z.ZERO;
    for (int i = 0; i < a.rows(); ++i) {
      for (int j = 0; j < a.rows(); ++j) {
        sum = sum.add(a.get(i, j).multiply(b.get(j, i)));
      }
    }
    return sum;
  }

  // The trace form on R[A] is positive definite exactly when A is diagonalizable
  // over R: multiplication by A is then self-adjoint, with the same minimal
  // polynomial as A. Conversely, in an eigenbasis tr(X^2) is a sum of squares.
  private static boolean test(final MatrixRing<Z> ring, final Matrix<Z> a) {
    final List<Matrix<Z>> basis = new ArrayList<>();
    final List<Z> norms = new ArrayList<>();
    Matrix<Z> v = ring.one();
    while (!v.equals(ring.zero())) {
      final Z norm = traceProduct(v, v);
      if (norm.signum() <= 0) {
        return false;
      }
      basis.add(v);
      norms.add(norm);
      if (basis.size() == a.rows()) {
        return true;
      }
      // Fraction-free Gram-Schmidt on successive powers of A.
      v = ring.multiply(a, v);
      for (int i = 0; i < basis.size(); ++i) {
        final Matrix<Z> u = basis.get(i);
        final Z dot = traceProduct(u, v);
        if (!dot.isZero()) {
          v = ring.subtract(ring.multiply(v, norms.get(i)), ring.multiply(u, dot));
        }
      }
    }
    return true;
  }

  private static Z count(final MatrixRing<Z> ring, final Matrix<Z> a, final Z[] entries, final int pos) {
    final int n = (int) a.rows();
    if (pos == n * n) {
      return test(ring, a) ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z entry : entries) {
      a.set(pos / n, pos % n, entry);
      sum = sum.add(count(ring, a, entries, pos + 1));
    }
    return sum;
  }

  /**
   * Construct the sequence.
   * @param entries distinct permitted entries
   */
  public RealDiagonalizableMatrices(final Z... entries) {
    super(1, n -> count(new MatrixRing<>(n, Integers.SINGLETON), new DefaultMatrix<>(n, n, Z.ZERO), entries, 0));
  }
}
