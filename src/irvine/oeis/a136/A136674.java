package irvine.oeis.a136;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A136674 Triangle T(n,k) read by rows: coefficient [x^k] of the polynomial p(n,x) with p(0,x) = 1, p(1,x) = 2 - x, p(2,x) = 1 - 4*x + x^2 and p(n,x) = (2-x)*p(n-1,x) - p(n-2,x) if n&gt;2.
 * @author Gregory Morse
 */
public class A136674 extends Triangle {

  /** Construct the sequence. */
  public A136674() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : (Z.valueOf(k).equals(Z.valueOf(n)) ? Z.NEG_ONE
      .pow(n) : (Z.valueOf(k).equals(Z.ZERO) ? Z.THREE.subtract(n) : get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact()), Math.toIntExact(k)).multiply(2)
      .subtract(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k)))
      .subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())))));
  }
}
