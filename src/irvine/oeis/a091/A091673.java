package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A091673 Numerator Q of probability P = Q(n)/365^(n-1) that exactly two out of n people share the same birthday.
 * @author Gregory Morse
 */
public class A091673 extends LambdaSequence {

  /** Construct the sequence. */
  public A091673() {
    super(2, A091673::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n))
      .multiply(Rationals.SINGLETON.sum(1, new Q(Z.valueOf(n))
      .divide(new Q(Z.TWO)).floor().longValueExact(), d ->
      new Q(Binomial.binomial(365, d)
      .multiply(Binomial.binomial(365 - d, n - (2 * d))))
      .divide(new Q(Z.TWO.pow(d)))))
      .divide(new Q(Z.valueOf(365))));
  }
}
