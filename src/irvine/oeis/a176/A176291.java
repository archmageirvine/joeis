package irvine.oeis.a176;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A176291 A symmetrical triangle based on Narayana numbers and Eulerian numbers of type B: T(n, k) = 2 + A060187(n, k) - 2*binomial(n, k)*binomial(n+1, k)/(k+1).
 * @author Gregory Morse
 */
public class A176291 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(n + 1, k + 1).add(2).subtract(Binomial.binomial(n, k).multiply(Binomial.binomial(n + 1, k)).multiply2().divide(k + 1));
  }
}
