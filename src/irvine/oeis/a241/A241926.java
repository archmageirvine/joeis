package irvine.oeis.a241;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A241926 Table read by antidiagonals: T(n,k) (n &gt;= 1, k &gt;= 1) is the number of necklaces with n black beads and k white beads.
 * @author Gregory Morse
 */
public class A241926 extends UpperLeftTriangle {

  /** Construct the sequence. */
  public A241926() {
    super(1);
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final long total = (long) n + k;
    Z sum = Z.ZERO;
    for (final Z div : Jaguar.factor(Functions.GCD.i(n, k)).divisors()) {
      final int d = div.intValueExact();
      sum = sum.add(Binomial.binomial(total / d, n / d).multiply(Functions.PHI.z(div)));
    }
    return sum.divide(total);
  }
}
