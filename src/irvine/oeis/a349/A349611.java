package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349611 Number of solutions to x^2 + y^2 + z^2 + w^2 &lt;= n^2, where x, y, z, w are positive odd integers.
 * @author Gregory Morse
 */
public class A349611 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    // Jacobi's four triangular numbers identity gives sigma(2k+1)
    // positive odd quadruples of norm squared 4(2k+1).
    ++mN;
    final long m = (long) mN * mN / 4;
    Z sum = Z.ZERO;
    for (long d = 1; d <= m; ) {
      final long q = m / d;
      final long end = m / q;
      // Sum the odd divisors in this constant-quotient interval.
      sum = sum.add(Z.valueOf((end + 1) / 2).square().subtract(Z.valueOf(d / 2).square()).multiply((q + 1) / 2));
      d = end + 1;
    }
    return sum;
  }
}
