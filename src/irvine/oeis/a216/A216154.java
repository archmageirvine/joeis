package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A216154 Triangle read by rows, T(n,k) n&gt;=0, k&gt;=0, generalization of A000255.
 * @author Gregory Morse
 */
public class A216154 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return get(n - 1, k - 1).add(Z.TWO.multiply(k).add(1).multiply(get(n - 1, k))).add(Z.valueOf(k).add(1).multiply(Z.valueOf(k).add(2)).multiply(get(n - 1, k + 1)));
  }
}
