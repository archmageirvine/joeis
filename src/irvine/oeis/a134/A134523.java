package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitTriangularMatrix;

/**
 * A134523 Triangle, read by rows, where column k of T = column 0 of matrix power T^{(k+1)(k+2)/2} for k&gt;=0, with T(n,0)=1 for n&gt;=0.
 * @author Gregory Morse
 */
public class A134523 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? Z.ONE : UnitTriangularMatrix.powerRow(this::get, n - k, Functions.TRIANGULAR.l(k + 1))[0];
  }
}
