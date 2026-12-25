package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A236696 Number of forests on n vertices consisting of labeled rooted trees of the same size.
 * @author Gregory Morse
 */
public class A236696 extends LambdaSequence {

  /** Construct the sequence. */
  public A236696() {
    super(1, A236696::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Functions.FACTORIAL.z(n))
      .divide(new Q(Functions.FACTORIAL.z(Z.valueOf(n)
      .divide(d).longValueExact())))
      .multiply(new Q(d)
      .pow(d.subtract(Z.ONE).longValueExact())
      .divide(new Q(Functions.FACTORIAL.z(d.longValueExact())))
      .pow(Z.valueOf(n)
      .divide(d).longValueExact()))));
  }
}
