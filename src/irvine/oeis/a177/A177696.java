package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A177696 Symmetrical triangle read by rows: T(n, k) = m*(T(n-1, k-1) + T(n-1, k)), where T(n, 1) = T(n, n) = n, and m = 2.
 * @author Gregory Morse
 */
public class A177696 extends Triangle {

  /** Construct the sequence. */
  public A177696() {
    setOffset(1);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.valueOf(n + 1) : get(n - 1, k - 1).add(get(n - 1, k)).multiply2();
  }
}
