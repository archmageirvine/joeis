package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A330511 Expansion of e.g.f. Sum_{k&gt;=1} arctan(x^k).
 * @author Gregory Morse
 */
public class A330511 extends LambdaSequence {

  /** Construct the sequence. */
  public A330511() {
    super(1, A330511::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n - 1))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      !Z.valueOf(n)
      .divide(d).mod(Z.TWO).isZero()
      ? new Q(Z.NEG_ONE)
      .pow(DivisorAggregate.integer(new Q(Z.valueOf(n)
      .divide(d)
      .subtract(Z.ONE))
      .divide(new Q(Z.TWO))).longValueExact())
      .multiply(new Q(d))
      : new Q(Z.ZERO))));
  }
}
