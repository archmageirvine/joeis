package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A193685 5-Stirling numbers of the second kind.
 * @author Gregory Morse
 */
public class A193685 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return Z.FIVE.add(k).multiply(get(n - 1, k)).add(get(n - 1, k - 1));
  }
}
