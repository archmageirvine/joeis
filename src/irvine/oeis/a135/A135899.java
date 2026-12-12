package irvine.oeis.a135;

import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * A135899
 * @author Gregory Morse
 */
public class A135899 extends Triangle {

  private final A135885 mSource = new A135885();

  @Override
  protected Z compute(final int n, final int k) {
    return n == k ? Z.ONE : mSource.get(n - 1, k);
  }
}
