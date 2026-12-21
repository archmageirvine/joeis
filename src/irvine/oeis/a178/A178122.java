package irvine.oeis.a178;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A178122 Triangle T(n,m) = A060187(n+1,m+1) + 2*binomial(n,m) - 2, read by rows.
 * @author Gregory Morse
 */
public class A178122 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(n + 1, k + 1).add(Binomial.binomial(n, k).multiply2()).subtract(2);
  }
}
