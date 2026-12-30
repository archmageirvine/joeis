package irvine.oeis.a103;

import irvine.math.q.Q;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A103474 Numerators of the raw moments of the distribution of areas for triangles picked at random in a triangle of unit area.
 * @author Gregory Morse
 */
public class A103474 extends RationalLambdaSequence {

  /** Construct the sequence. */
  public A103474() {
    // Index n corresponds to moment n-1.
    super(1, n -> {
      Q sum = new Q(2, n + 1);
      for (long k = 0; k < n; ++k) {
        sum = sum.add(new Q(Z.ONE, Binomial.binomial(n - 1, k).multiply(Binomial.binomial(n + 1, k + 1)).multiply(n)));
      }
      return sum.multiply(24).divide(n).divide(n + 1).divide(n + 1).divide(n + 2).divide(n + 2);
    });
  }
}
