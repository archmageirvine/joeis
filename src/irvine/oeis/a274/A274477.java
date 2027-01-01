package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a134.A134049;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A274477 a(n) = n! times the entry in row n, column 0 of the matrix logarithm of A134049 (rows and columns indexed from 0).
 * @author Gregory Morse
 */
public class A274477 extends Sequence0 {

  private final A134049 mT = new A134049();
  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    for (int k = 0; k <= mN; ++k) {
      mT.next();
    }
    // Conjugate by diag(n!) to obtain the exponential generating function coefficients.
    return UnitTriangularMatrix.logarithmRow((i, j) -> mT.get(i, j).multiply(Functions.FACTORIAL.z(i).divide(Functions.FACTORIAL.z(j))), mN)[0];
  }
}
