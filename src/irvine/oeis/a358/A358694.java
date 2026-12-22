package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A358694 Triangle read by rows. Coefficients of the polynomials H(n, x) = Sum_{k=0..n-1} Sum_{i=0..k} abs(Stirling1(n, n - i)) * x^(n - k) in ascending order of powers.
 * @author Gregory Morse
 */
public class A358694 extends Triangle {

  /** Construct the sequence. */
  public A358694() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return Z.valueOf(k).equals(Z.valueOf(n)) ? Z.ONE : ((Z.valueOf(k)
      .compareTo(Z.ZERO) <= 0) ? Z.ZERO : (Z.valueOf(k).equals(Z.ONE) ? get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact()), Math.toIntExact(1)).multiply(n) : get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))
      .add(Z.valueOf(n).subtract(1).multiply(get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact()), Math.toIntExact(k))))));
  }
}
