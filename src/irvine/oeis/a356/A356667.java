package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A356667 Expansion of e.g.f. Sum_{k&gt;=0} x^k / (1 - k*x^k/k!).
 * @author Gregory Morse
 */
public class A356667 extends LambdaSequence {

  /** Construct the sequence. */
  public A356667() {
    super(0, A356667::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n == 0
      ? new Q(Z.ONE)
      : new Q(Functions.FACTORIAL.z(n))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Z.ONE)
      .divide(new Q(Functions.FACTORIAL.z(d.subtract(Z.ONE).longValueExact()))
      .pow(Z.valueOf(n)
      .divide(d)
      .subtract(Z.ONE).longValueExact())))));
  }
}
