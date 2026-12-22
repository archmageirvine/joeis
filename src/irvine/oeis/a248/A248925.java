package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A248925 Triangle in which row n consists of the coefficients in Sum_{m=0..n} x^m * Product_{k=m+1..n} (1-k*x), as read by rows.
 * @author Gregory Morse
 */
public class A248925 extends Triangle {

  /** Construct the sequence. */
  public A248925() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.valueOf(n)) < 0) ? get(Math.toIntExact(Z.valueOf(n)
      .subtract(1).longValueExact()), Math.toIntExact(k)) : Z.ONE)
      .subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).multiply(n));
  }
}
