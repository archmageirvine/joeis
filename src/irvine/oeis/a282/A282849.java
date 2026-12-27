package irvine.oeis.a282;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A282849 Number of divisors k of n such that (n + k^2)/k is a prime.
 * @author Gregory Morse
 */
public class A282849 extends LambdaSequence {

  /** Construct the sequence. */
  public A282849() {
    super(1, A282849::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), k ->
      Z.valueOf(DivisorAggregate.integer(new Q(Z.valueOf(n)
      .add(k.square()))
      .divide(new Q(k))).isProbablePrime()
      ? 1
      : 0));
  }
}
