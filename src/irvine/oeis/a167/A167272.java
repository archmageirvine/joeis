package irvine.oeis.a167;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A167272 Row sums of triangle A167271.
 * @author Gregory Morse
 */
public class A167272 extends LambdaSequence {

  /** Construct the sequence. */
  public A167272() {
    super(1, A167272::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      !d.mod(Z.TWO).isZero()
      ? Z.ONE
      : Binomial.binomial(DivisorAggregate.integer(new Q(Z.valueOf(n)
      .divide(d))
      .add(new Q(d)
      .divide(new Q(Z.TWO)))
      .subtract(new Q(Z.ONE))).longValueExact(), DivisorAggregate.integer(new Q(d)
      .divide(new Q(Z.TWO))).longValueExact()));
  }
}
