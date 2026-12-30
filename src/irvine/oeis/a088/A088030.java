package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * A088030 Smallest k such that k^3 -1 is a squarefree number with n prime divisors. a(n) = A088029(n)^(1/3).
 * @author Sean A. Irvine
 */
public class A088030 extends A088029 {

  @Override
  protected Z select(final Z n) {
    return Functions.CBRT.z(n);
  }
}
