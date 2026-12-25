package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A265943 E.g.f.: Sum_{n&gt;=1} x^(n^2) * exp(3*x^n) / n!.
 * @author Gregory Morse
 */
public class A265943 extends LambdaSequence {

  /** Construct the sequence. */
  public A265943() {
    super(1, A265943::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n < 1
      ? new Q(Z.ZERO)
      : DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Z.valueOf(3))
      .pow(d.subtract(Z.valueOf(n)
      .divide(d)).longValueExact())
      .multiply(new Q(Binomial.binomial(d.longValueExact(), Z.valueOf(n)
      .divide(d).longValueExact())))
      .multiply(new Q(Functions.FACTORIAL.z(n)))
      .divide(new Q(Functions.FACTORIAL.z(d.longValueExact())))));
  }
}
