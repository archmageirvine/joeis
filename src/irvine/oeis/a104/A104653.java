package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A104653 Number of topologically distinct trees with n vertices, including Steiner trees.
 * @author Gregory Morse
 */
public class A104653 extends LambdaSequence {

  /** Construct the sequence. */
  public A104653() {
    super(1, A104653::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(Rationals.SINGLETON.sum(0, n - 2, d ->
      new Q(Binomial.binomial(n, d + 2)
      .multiply(Functions.FACTORIAL.z((n + d) - 2)))
      .divide(new Q(Functions.FACTORIAL.z(d)
      .multiply(Z.TWO.pow(d))))));
  }
}
