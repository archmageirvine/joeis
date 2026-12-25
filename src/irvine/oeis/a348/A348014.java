package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A348014 Triangle, read by rows, with row n forming the coefficients in Product_{k=0..n} (1 + k^k*x).
 * @author Gregory Morse
 */
public class A348014 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    return get(n - 1, k).add(Z.valueOf(n).pow(n).multiply(get(n - 1, k - 1)));
  }
}
