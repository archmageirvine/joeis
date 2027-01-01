package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a179.A179430;

/**
 * A274570 Triangle, read by rows, that transforms diagonals in the array A274390 of coefficients in successive iterations of Euler's tree function (A000169).
 * @author Gregory Morse
 */
public class A274570 extends A179430 {

  private final A274390 mTable = new A274390();

  @Override
  protected Z polynomial(final int n, final int x) {
    return mTable.coefficient(x + n, n);
  }

  @Override
  protected Q scale(final int n, final int k) {
    return new Q(Functions.FACTORIAL.z(n - k).multiply(Functions.FACTORIAL.z(k + 1)), Functions.FACTORIAL.z(n + 1));
  }
}
