package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A177984 A symmetrical triangle of polynomial coefficients:p(x,n)=If[n == 0, 1, (1 - x)^(n + 1)*Sum[((2*k + 1)^n + (k + 1)^n + k^n)*x^k, {k, 0, Infinity}]/2].
 * @author Gregory Morse
 */
public class A177984 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return k == 0 || k == n ? Z.ONE : mB.a(n + 1, k + 1).add(Functions.EULERIAN1.z(n, k)).add(Functions.EULERIAN1.z(n, k - 1)).divide2();
  }
}
