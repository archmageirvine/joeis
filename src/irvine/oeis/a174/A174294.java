package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A174294 Triangle T(n,k), read by rows, T(n,k) = (T(n-1,k-1) + T(n-2,k-1)) - (T(n-1,k) + T(n-2,k)), with T(n, 0) = T(n, k) = 1 and T(n, 1) = (n mod 2).
 * @author Gregory Morse
 */
public class A174294 extends Triangle {

  /** Construct the sequence. */
  public A174294() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : ((Z.valueOf(k).equals(Z.ZERO) || Z.valueOf(k).equals(Z.valueOf(n))) ? Z.ONE : (Z.valueOf(k).equals(Z.ONE) ? Z.valueOf(n).mod(Z.TWO) : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact())).add(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()), Math.toIntExact(k))).subtract(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k)))));
  }
}
