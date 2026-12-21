package irvine.oeis.a176;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A176490 Triangle T(n,k) = A008292(n+1,k+1) + A060187(n+1,k+1)- 1 read along rows 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A176490 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(n + 1, k + 1).add(Functions.EULERIAN1.z(n + 1, k)).subtract(1);
  }
}
