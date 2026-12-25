package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A403564 Number of numbers k &lt; n not dividing n such that gcd(n,k) is semiprime.
 * @author Gregory Morse
 */
public class A403564 extends LambdaSequence {

  /** Construct the sequence. */
  public A403564() {
    super(1, A403564::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(Functions.BIG_OMEGA.z(d.longValueExact())
      .compareTo(Z.TWO) == 0
      ? 1
      : 0)
      .multiply(Functions.PHI.z(Z.valueOf(n)
      .divide(d).longValueExact())
      .subtract(Z.ONE)));
  }
}
