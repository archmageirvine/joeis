package irvine.oeis.a160;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A160480 The Beta triangle read by rows.
 * @author Gregory Morse
 */
public class A160480 extends Triangle {

  /** Construct the sequence. */
  public A160480() {
    setOffset(2);
    hasRAM(false);
  }

  @Override
  protected Z compute(final int n, final int k) {
    final long b = 2L * n + 1;
    return (n == 0 ? Z.ZERO : get(n - 1, k).multiply(b * b)).subtract(k == 0 ? Functions.FACTORIAL.z(2 * n) : get(n - 1, k - 1));
  }
}
