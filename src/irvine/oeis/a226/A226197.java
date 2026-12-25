package irvine.oeis.a226;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A226197 Numbers of vectors with 2*n integers such that each element is either 1 or -1, and their sum &gt; n.
 * @author Gregory Morse
 */
public class A226197 extends LambdaSequence {

  /** Construct the sequence. */
  public A226197() {
    super(1, A226197::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(Rationals.SINGLETON.sum(Z.ONE.add(new Q(Z.valueOf(n))
      .divide(new Q(Z.TWO)).floor()).longValueExact(), n, d ->
      new Q(Functions.FACTORIAL.z(2 * n))
      .divide(new Q(Functions.FACTORIAL.z(n - d)
      .multiply(Functions.FACTORIAL.z(n + d))))));
  }
}
