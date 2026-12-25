package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A113181 Number of unrooted two-vertex (or, dually, two-face) regular planar maps of even valency 2n considered up to orientation-preserving homeomorphism.
 * @author Gregory Morse
 */
public class A113181 extends LambdaSequence {

  /** Construct the sequence. */
  public A113181() {
    super(1, A113181::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Binomial.binomial(2 * n, n))
      .divide(new Q(Z.valueOf(4)))
      .add(new Q(Z.ONE)
      .divide(new Q(Z.valueOf(4)
      .multiply(Z.valueOf(n))))
      .multiply(new Q(DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)), d ->
      Functions.PHI.z(d.longValueExact())
      .multiply(Binomial.binomial(Z.TWO.multiply(Z.valueOf(n))
      .divide(d)
      .subtract(Z.ONE).longValueExact(), new Q(Z.valueOf(n))
      .divide(new Q(d)).floor().longValueExact())
      .pow(2)))))));
  }
}
