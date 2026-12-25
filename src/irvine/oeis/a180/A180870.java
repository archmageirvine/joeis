package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A180870 D(n, x) is the Dirichlet kernel sin((n+1/2)x)/sin(x/2). The triangle gives in row n the coefficients of descending powers of x of the polynomial D(n, arccos(x)).
 * @author Gregory Morse
 */
public class A180870 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (k == 0) {
      return Z.ONE.shiftLeft(n);
    }
    return Z.NEG_ONE.pow(k).add(1).multiply(get(n - 1, k)).subtract(Z.NEG_ONE.pow(k).multiply(get(n - 1, k - 1)));
  }
}
