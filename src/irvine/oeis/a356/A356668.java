package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A356668 Expansion of e.g.f. Sum_{k&gt;=0} x^k / (k! - k*x^k).
 * @author Gregory Morse
 */
public class A356668 extends LambdaSequence {

  /** Construct the sequence. */
  public A356668() {
    super(0, A356668::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n == 0
      ? new Q(Z.ONE)
      : new Q(Functions.FACTORIAL.z(n))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Z.ONE)
      .divide(new Q(d)
      .multiply(new Q(Functions.FACTORIAL.z(d.subtract(Z.ONE).longValueExact()))
      .pow(Z.valueOf(n)
      .divide(d).longValueExact()))))));
  }
}
