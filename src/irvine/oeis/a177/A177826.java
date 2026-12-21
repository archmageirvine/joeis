package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A177826 Sub-triangle of A060187: even-indexed entries of even-indexed rows.
 * @author Gregory Morse
 */
public class A177826 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(2L * n + 1, 2L * k + 1);
  }
}
