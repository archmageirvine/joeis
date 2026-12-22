package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A192011 Let P(0,x) = -1, P(1,x) = 2*x, and P(n,x) = x*P(n-1,x) - P(n-2,x) for n &gt; 1. This sequence is the triangle of polynomial coefficients in order of decreasing exponents.
 * @author Gregory Morse
 */
public class A192011 extends Triangle {

  /** Construct the sequence. */
  public A192011() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : ((Z.valueOf(n).equals(Z.ZERO) && Z.valueOf(k).equals(Z.ZERO)) ? Z.valueOf(-1) : (Z.valueOf(k).equals(Z.ZERO) ? Z.TWO : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k)).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(2).longValueExact())))));
  }
}
