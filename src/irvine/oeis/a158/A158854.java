package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A158854 Triangle T(n,k) read by rows: coefficient [x^k] of the polynomial (1-x)^(1+floor(n/2))* (1+x)^floor((n-1)/2) in row n, column k.
 * @author Gregory Morse
 */
public class A158854 extends Triangle {

  @Override
  protected Z compute(final int n, final int k) {
    if (n == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 0) {
      return Z.ONE;
    }
    if (n == 1 && k == 1) {
      return Z.NEG_ONE;
    }
    if (n == 2 && k == 0) {
      return Z.ONE;
    }
    if (n == 2 && k == 1) {
      return Z.valueOf(-2);
    }
    if (n == 2 && k == 2) {
      return Z.ONE;
    }
    return get(n - 2, k).subtract(get(n - 2, k - 2));
  }
}
