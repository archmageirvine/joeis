package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.a000.A000166;
import irvine.oeis.triangle.Triangle;

/**
 * A276995 Triangle read by rows, T(n,k) = k^(n-k)*(n-k)!*Sum_{j=0..n-k}(-1)^j/j! for 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A276995 extends Triangle {

  private final A000166 mDerangements = new A000166();

  @Override
  protected Z compute(final int n, final int k) {
    return mDerangements.a(n - k).multiply(Z.valueOf(k).pow(n - k));
  }
}
