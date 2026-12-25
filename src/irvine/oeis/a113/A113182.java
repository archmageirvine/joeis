package irvine.oeis.a113;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A113182 Number of unrooted two-vertex (or, dually, two-face) regular planar maps of valency n considered up to orientation-preserving homeomorphism.
 * @author Gregory Morse
 */
public class A113182 extends LambdaSequence {

  /** Construct the sequence. */
  public A113182() {
    super(1, A113182::compute);
  }

  private static final A113181 EVEN_VALENCY = new A113181();

  private static Z compute(final long n) {
    if ((n & 1) == 0) {
      return EVEN_VALENCY.a(n / 2);
    }
    final Z sum = DivisorAggregate.sum(Z.valueOf(n), d -> {
      final long k = (n - 1) / (2 * d.longValueExact());
      return Functions.PHI.z(d).multiply(Binomial.binomial(2 * k, k).square());
    });
    return sum.add(Binomial.binomial(n - 1, (n - 1) / 2).multiply(n)).divide(2 * n);
  }
}
