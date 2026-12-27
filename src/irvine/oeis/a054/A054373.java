package irvine.oeis.a054;

import irvine.math.api.Matrix;
import irvine.math.group.IntegerField;
import irvine.math.group.MatrixField;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054373 Table of resultants for Hermite polynomials H_k(x) and H_n(x).
 * @author Sean A. Irvine
 */
public class A054373 extends Sequence1 {

  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 1;
    }
    if (mM == mN || (mM & mN & 1) != 0) {
      return Z.ZERO;
    }
    // In the Hermite basis modulo H_m, multiplication by 2x is
    // tridiagonal: 2x H_j = H_{j+1} + 2j H_{j-1}. Thus we need
    // only an m by m determinant, rather than the Sylvester matrix.
    final MatrixField<Z> ring = new MatrixField<>(mM, IntegerField.SINGLETON);
    Matrix<Z> prev = ring.zero();
    Matrix<Z> p = ring.one();
    for (int k = 0; k < mN; ++k) {
      final Matrix<Z> next = new DefaultMatrix<>(mM, mM, Z.ZERO);
      for (int i = 0; i < mM; ++i) {
        for (int j = 0; j < mM; ++j) {
          Z t = i == 0 ? Z.ZERO : p.get(i - 1, j);
          if (i + 1 < mM) {
            t = t.add(p.get(i + 1, j).multiply(2L * (i + 1)));
          }
          next.set(i, j, t.subtract(prev.get(i, j).multiply(2L * k)));
        }
      }
      prev = p;
      p = next;
    }
    // Multiply the product of H_n over the roots of H_m by lc(H_m)^n.
    return ring.det(p).shiftLeft((long) mM * mN);
  }
}
