package irvine.oeis.a177;

import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A177827 Sub-triangle of A060187 formed by taking every third-indexed term of every third row.
 * @author Gregory Morse
 */
public class A177827 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(3L * n + 1, 3L * k + 1);
  }
}
