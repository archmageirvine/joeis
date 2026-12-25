package irvine.oeis.a362;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A362848 a(n) = Sum_{k=0..n} 4^k * Gamma(n + k + 1/2) / Gamma(n - k + 1/2). Row sums of A362847.
 * @author Gregory Morse
 */
public class A362848 extends LambdaSequence {

  /** Construct the sequence. */
  public A362848() {
    super(0, A362848::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(Rationals.SINGLETON.sum(0, n, d ->
      new Q(Functions.MULTIFACTORIAL.z(2, (2 * (n + d)) - 1))
      .divide(new Q(Functions.MULTIFACTORIAL.z(2, (2 * (n - d)) - 1)))));
  }
}
