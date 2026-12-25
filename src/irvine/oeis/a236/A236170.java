package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A236170 Number of partitions of n which have nonconstant reversal sums, as defined in Comments.
 * @author Gregory Morse
 */
public class A236170 extends LambdaSequence {

  /** Construct the sequence. */
  public A236170() {
    super(1, A236170::compute);
  }

  private static Z compute(final long n) {
    return Functions.PARTITIONS.z(n)
      .subtract(DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)), d ->
      Binomial.binomial(new Q(Z.valueOf(n))
      .divide(new Q(d)).floor()
      .add(new Q(d)
      .divide(new Q(Z.TWO)).floor())
      .subtract(Z.ONE).longValueExact(), new Q(d)
      .divide(new Q(Z.TWO)).floor().longValueExact())));
  }
}
