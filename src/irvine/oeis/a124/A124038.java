package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A124038 Triangle read by rows: T(n, k) = T(n-1, k-1) - T(n-2, k), with T(n, n) = 1, T(n, n-1) = -2.
 * @author Gregory Morse
 */
public class A124038 extends Triangle {

  /** Construct the sequence. */
  public A124038() {
    setOffset(0);
  }

  @Override
  public Z compute(final int n, final int k) {
    return ((Z.valueOf(k).compareTo(Z.ZERO) < 0) || (Z.valueOf(k)
      .compareTo(Z.valueOf(n)) > 0)) ? Z.ZERO : ((Z.valueOf(k).compareTo(Z.valueOf(n)
      .subtract(2)) > 0) ? Z.valueOf(k).subtract(n).add(Z.NEG_ONE.pow(Z.valueOf(n)
      .subtract(k))) : get(Math.toIntExact(Z.valueOf(n).subtract(1).longValueExact()),
      Math.toIntExact(Z.valueOf(k).subtract(1).longValueExact()))
      .subtract(get(Math.toIntExact(Z.valueOf(n).subtract(2).longValueExact()), Math.toIntExact(k))));
  }
}
