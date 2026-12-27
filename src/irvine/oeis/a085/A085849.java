package irvine.oeis.a085;

import irvine.math.cr.SeriesEulerProduct;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.a010.A010815;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A085849 Decimal expansion of the probability that two m X m and n X n matrices (m,n large) have relatively prime determinants.
 * @author Gregory Morse
 */
public class A085849 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A085849() {
    this(DirectSequence.create(new A010815()));
  }

  private A085849(final DirectSequence euler) {
    // F(x) = 1 - (1 - prod_{j>=1}(1-x^j))^2.
    super(0, SeriesEulerProduct.product(k -> {
      Z sum = Z.ZERO;
      for (int j = 1; j < k; ++j) {
        sum = sum.subtract(euler.a(j).multiply(euler.a(k - j)));
      }
      return new Q(sum);
    }));
  }
}
