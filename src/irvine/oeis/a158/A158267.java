package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A158267 Inverse Euler transform of A156305.
 * @author Gregory Morse
 */
public class A158267 extends LambdaSequence {

  /** Construct the sequence. */
  public A158267() {
    super(1, A158267::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Z.ONE)
      .divide(new Q(Z.valueOf(n)))
      .multiply(new Q(DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.SIGMA.z(1, d)
      .multiply(Binomial.binomial(Z.TWO.multiply(d)
      .subtract(Z.ONE).longValueExact(), d.longValueExact()))
      .multiply(Functions.MOBIUS.z(Z.valueOf(n)
      .divide(d).longValueExact()))))));
  }
}
