package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A356584 Number of instances of the stable roommates problem of cardinality n (extension to instances of odd cardinality).
 * @author Gregory Morse
 */
public class A356584 extends LambdaSequence {

  /** Construct the sequence. */
  public A356584() {
    super(1, A356584::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Functions.FACTORIAL.z(n - 1)
      .multiply(d)
      .pow(d.longValueExact()))
      .divide(new Q(Z.valueOf(n)
      .pow(d.longValueExact())
      .multiply(Functions.FACTORIAL.z(d.longValueExact()))))));
  }
}
