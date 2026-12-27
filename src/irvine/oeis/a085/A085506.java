package irvine.oeis.a085;

import irvine.math.api.Matrix;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.SmallDenseMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A085506 Number of {-1,0,1} n X n matrices that have (real and) positive eigenvalues.
 * @author Gregory Morse
 */
public class A085506 extends Sequence1 {

  private int mN = 0;

  private Z count(final MatrixRing<Z> ring, final Matrix<Z> a, final int i, final int j, final int trace) {
    if (i == mN - 1) {
      // The accumulated sum is half the trace of the square.
      return trace == 0 && ring.pow(a, mN).equals(ring.zero()) ? Z.ONE : Z.ZERO;
    }
    if (j == mN) {
      return count(ring, a, i + 1, i + 2, trace);
    }
    Z sum = Z.ZERO;
    // Simultaneously negating row and column j lets us fix the
    // first nonzero sign in each pair incident with vertex 0.
    for (int x = i == 0 ? 0 : -1; x <= 1; ++x) {
      a.set(i, j, Z.valueOf(x));
      for (int y = i == 0 && x == 0 ? 0 : -1; y <= 1; ++y) {
        a.set(j, i, Z.valueOf(y));
        final Z t = count(ring, a, i, j + 1, trace + x * y);
        sum = sum.add(i == 0 && (x != 0 || y != 0) ? t.multiply2() : t);
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    // AM-GM and the positive integral determinant force trace n
    // and all eigenvalues 1. Subtract the identity and test nilpotence.
    ++mN;
    return count(new MatrixRing<>(mN, Integers.SINGLETON), new SmallDenseMatrix<>(mN, mN, Z.ZERO), 0, 1, 0);
  }
}
