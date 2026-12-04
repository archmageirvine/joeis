package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163528;

/**
 * A402775 allocated for Francisco J. Mu\u00f1oz.
 * @author Sean A. Irvine
 */
public class A402775 extends A163528 {

  @Override
  protected Z select(final long x, final long y) {
    return Functions.GCD.z(x + 1, y + 1);
  }
}
