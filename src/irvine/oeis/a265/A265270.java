package irvine.oeis.a265;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A265270 E.g.f.: Sum_{n&gt;=0} (n*y + x^n)^n / n!  -  Sum_{n&gt;=0} n^n*y^n / n!  at y=1.
 * @author Gregory Morse
 */
public class A265270 extends LambdaSequence {

  /** Construct the sequence. */
  public A265270() {
    super(1, A265270::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(d)
      .pow(d.subtract(Z.valueOf(n)
      .divide(d)).longValueExact())
      .multiply(new Q(Binomial.binomial(d.longValueExact(), Z.valueOf(n)
      .divide(d).longValueExact())))
      .multiply(new Q(Functions.FACTORIAL.z(n)))
      .divide(new Q(Functions.FACTORIAL.z(d.longValueExact())))));
  }
}
