package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A345093 a(n) = Sum_{d^2|n} n^abs(mu(n-d)).
 * @author Gregory Morse
 */
public class A345093 extends LambdaSequence {

  /** Construct the sequence. */
  public A345093() {
    super(1, A345093::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n == 1
      ? new Q(Z.ONE)
      : DivisorAggregate.sumQ(Z.valueOf(n), d ->
      d.isSquare()
      ? new Q(Z.valueOf(n))
      .pow(Functions.MOBIUS.z(Z.valueOf(n)
      .subtract(Functions.SQRT.z(d.longValueExact())).longValueExact()).abs().longValueExact())
      : new Q(Z.ZERO)));
  }
}
