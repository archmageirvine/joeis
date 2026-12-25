package irvine.oeis.a101;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A101610 n! * Sum[k=1..ceiling(n/2), 1/k].
 * @author Gregory Morse
 */
public class A101610 extends LambdaSequence {

  /** Construct the sequence. */
  public A101610() {
    super(1, A101610::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n))
      .multiply(Rationals.SINGLETON.sum(1, new Q(Z.valueOf(n))
      .divide(new Q(Z.TWO)).negate().floor().negate().longValueExact(), d ->
      new Q(Z.ONE)
      .divide(new Q(Z.valueOf(d))))));
  }
}
