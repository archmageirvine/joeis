package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A328193 Expansion of e.g.f. Sum_{k&gt;=1} log(1/(1 + (-x)^k/k)).
 * @author Gregory Morse
 */
public class A328193 extends LambdaSequence {

  /** Construct the sequence. */
  public A328193() {
    super(1, A328193::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Z.NEG_ONE)
      .pow(Z.valueOf(n)
      .subtract(d).longValueExact())
      .divide(new Q(d.multiply(Z.valueOf(n)
      .divide(d)
      .pow(d.longValueExact())))))));
  }
}
