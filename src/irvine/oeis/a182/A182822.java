package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A182822 Exponential Riordan array, defining orthogonal polynomials related to permutations without double falls.
 * @author Gregory Morse
 */
public class A182822 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return get(n - 1, k - 1).add(Z.valueOf(k).add(1).multiply(get(n - 1, k))).add(Z.valueOf(k).add(1).square().multiply(get(n - 1, k + 1)));
  }
}
