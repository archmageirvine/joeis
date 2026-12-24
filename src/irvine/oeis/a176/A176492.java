package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A176492 Triangle T(n,k) = A176491(n,k) + A008292(n+1,k+1) - 1 read along rows 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A176492 extends A176491 {

  @Override
  protected Z compute(final int n, final int k) {
    return super.compute(n, k).add(Functions.EULERIAN1.z(n + 1, k)).subtract(1);
  }
}
