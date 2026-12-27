package irvine.oeis.a104;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A104505 Triangle, read by rows, equal to the right-hand side of the triangle A084610, with row n listing the coefficients of (1+x-x^2)^n: T(n,k) = [x^(n+k)] (1+x-x^2)^n, for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A104505 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    // The coefficients equidistant from the center differ by a factor (-1)^k.
    return k == 0 ? get(n - 1, 0).add(get(n - 1, 1).multiply2())
      : get(n - 1, k).add(get(n - 1, k + 1)).subtract(get(n - 1, k - 1));
  }
}
