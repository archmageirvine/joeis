package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A154986 Triangle T(n, k) = coefficients of p(x, n) where p(x,n) = (x+1)*p(x, n-1) + n*(n-1)*x*p(x, n-2), read by rows.
 * @author Gregory Morse
 */
public class A154986 extends Triangle {

  /** Construct the sequence. */
  public A154986() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return (Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)).add(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))).add(Z.valueOf(n).subtract(1).multiply(n).multiply(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))));
  }
}
