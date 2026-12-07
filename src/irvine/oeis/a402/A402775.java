package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a163.A163528;

/**
 * A402775 a(n) = gcd(x(n)+1, y(n)+1), where (x(n), y(n)) is the n-th point (n &gt;= 0) of the Peano space-filling curve on the nonnegative integer lattice.
 * @author Sean A. Irvine
 */
public class A402775 extends A163528 {

  @Override
  protected Z select(final long x, final long y) {
    return Functions.GCD.z(x + 1, y + 1);
  }
}
