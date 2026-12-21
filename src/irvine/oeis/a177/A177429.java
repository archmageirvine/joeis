package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a060.A060187;
import irvine.oeis.triangle.Triangle;

/**
 * A177429 Triangle read by rows: T(n,m)=A060187(1+n,1+m) *n! / (n-m)!.
 * @author Gregory Morse
 */
public class A177429 extends Triangle {

  private final A060187 mB = new A060187();

  @Override
  protected Z compute(final int n, final int k) {
    return mB.a(n + 1, k + 1).multiply(Functions.FALLING_FACTORIAL.z(n, k));
  }
}
