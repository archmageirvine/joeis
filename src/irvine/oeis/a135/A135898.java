package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135898
 * @author Gregory Morse
 */
public class A135898 extends Triangle {

  private final A135880 mSource = new A135880();

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mSource.get(n - 1, k - 1);
  }
}
