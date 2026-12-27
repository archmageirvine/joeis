package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A330506 Expansion of e.g.f. Sum_{k&gt;=1} arcsin(x^k).
 * @author Gregory Morse
 */
public class A330506 extends LambdaSequence {

  /** Construct the sequence. */
  public A330506() {
    super(1, A330506::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      d.mod(Z.TWO)
      .compareTo(Z.ZERO) != 0
      ? new Q(Functions.MULTIFACTORIAL.z(2, d.subtract(Z.TWO).longValueExact())
      .square())
      .divide(new Q(Functions.FACTORIAL.z(d.longValueExact())))
      : new Q(Z.ZERO))));
  }
}
