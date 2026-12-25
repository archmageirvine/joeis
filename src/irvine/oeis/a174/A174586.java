package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A174586 Number of n X n (0,1) matrices with two 1's in each row having positive permanent.
 * @author Gregory Morse
 */
public class A174586 extends LambdaSequence {

  /** Construct the sequence. */
  public A174586() {
    super(1, A174586::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.FACTORIAL.z(n))
      .divide(new Q(Z.TWO.pow(n)))
      .multiply(Rationals.SINGLETON.sum(0, n, d ->
      new Q(Z.TWO.multiply(Z.valueOf(d))
      .subtract(Z.ONE)
      .multiply(Functions.MULTIFACTORIAL.z(2, (2 * d) - 1))
      .multiply(Binomial.binomial(n, d)))
      .multiply(new Q(Z.TWO.multiply(Z.valueOf(n))
      .subtract(Z.ONE))
      .pow((n - d) - 1)))));
  }
}
