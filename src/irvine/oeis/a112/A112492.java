package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A112492 Triangle from inverse scaled Pochhammer symbols.
 * @author Gregory Morse
 */
public class A112492 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.valueOf(1);
    }
    if (k == n) {
      return Z.valueOf(1);
    }
    return new Q(Z.valueOf(k).add(1)).pow(Z.valueOf(n).subtract(k).longValueExact()).multiply(get(n - 1, k - 1)).add(Functions.FACTORIAL.z(k).multiply(get(n - 1, k))).toZ();
  }
}
