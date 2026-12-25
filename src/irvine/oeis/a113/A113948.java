package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A113948 Number of non-equivalent (2n+1)-fold branched coverings of the Klein bottle with one cyclic branch point.
 * @author Gregory Morse
 */
public class A113948 extends LambdaSequence {

  /** Construct the sequence. */
  public A113948() {
    super(0, A113948::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Z.TWO)
      .multiply(DivisorAggregate.sumQ(Z.TWO.multiply(Z.valueOf(n))
      .add(Z.ONE), d ->
      new Q(Functions.FACTORIAL.z(d.longValueExact()))
      .multiply(new Q(Z.TWO.multiply(Z.valueOf(n))
      .add(Z.ONE)
      .divide(d))
      .pow(d.subtract(Z.ONE).longValueExact()))
      .multiply(new Q(Functions.PHI.z(Z.TWO.multiply(Z.valueOf(n))
      .add(Z.ONE)
      .divide(d).longValueExact())))
      .divide(new Q(d.add(Z.ONE))))));
  }
}
