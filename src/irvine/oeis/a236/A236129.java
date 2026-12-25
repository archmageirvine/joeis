package irvine.oeis.a236;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A236129 Number of partitions of n that have constant reversal sums; see Comments.
 * @author Gregory Morse
 */
public class A236129 extends LambdaSequence {

  /** Construct the sequence. */
  public A236129() {
    super(1, A236129::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)), d ->
      Binomial.binomial(new Q(Z.valueOf(n))
      .divide(new Q(d)).floor()
      .add(new Q(d)
      .divide(new Q(Z.TWO)).floor())
      .subtract(Z.ONE).longValueExact(), new Q(d)
      .divide(new Q(Z.TWO)).floor().longValueExact()));
  }
}
