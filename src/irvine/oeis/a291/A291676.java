package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A291676 Main diagonal of A291656.
 * @author Gregory Morse
 */
public class A291676 extends LambdaSequence {

  /** Construct the sequence. */
  public A291676() {
    super(0, A291676::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(new Q(Functions.MULTIFACTORIAL.z(2, (2 * n) - 1)
      .pow(n))
      .multiply(Rationals.SINGLETON.sum(1, n, d ->
      new Q(Z.ONE)
      .divide(new Q(Z.TWO.multiply(Z.valueOf(d))
      .subtract(Z.ONE)
      .pow(n))))));
  }
}
