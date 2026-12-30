package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.a004.A004719;
import irvine.oeis.triangle.Triangle;

/**
 * A306309 The "zeroless Pascal triangle" read by rows.
 * @author Gregory Morse
 */
public class A306309 extends Triangle {

  private final A004719 mDeleteZeros = new A004719();

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : mDeleteZeros.a(get(n - 1, k - 1).add(get(n - 1, k)));
  }
}
