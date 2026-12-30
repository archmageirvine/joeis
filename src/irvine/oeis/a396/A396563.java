package irvine.oeis.a396;

import irvine.math.function.Functions;
import irvine.math.group.MatrixRing;
import irvine.math.matrix.DefaultMatrix;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A396563 Array read by ascending antidiagonals: A(n, k) is the determinant of the k X k matrix, where the (i, j)-th entry is |Stirling1(n + i + 2, n + j)|.
 * @author Gregory Morse
 */
public class A396563 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A396563() {
    super(0, 0, 0, 1, (n, k) -> {
      if (k == 0) {
        return Z.ONE;
      }
      final DefaultMatrix<Z> m = new DefaultMatrix<>(k, k, Z.ZERO);
      for (int i = 0; i < k; ++i) {
        for (int j = 0; j < Math.min(k, i + 3); ++j) {
          m.set(i, j, Functions.STIRLING1.z(n + i + 3, n + j + 1).abs());
        }
      }
      return new MatrixRing<>(k, Integers.SINGLETON).det(m);
    });
  }
}
