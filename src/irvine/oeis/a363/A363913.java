package irvine.oeis.a363;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A363913 a(n) = Sum_{k=0..n} divides(k, n) * 3^k, where divides(k, n) = 1 if k divides n, otherwise 0.
 * @author Gregory Morse
 */
public class A363913 extends LambdaSequence {

  /** Construct the sequence. */
  public A363913() {
    super(0, A363913::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(n == 0
      ? new Q(Z.ONE)
      : new Q(Z.valueOf(3))
      .multiply(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      new Q(Z.valueOf(3))
      .pow(d.subtract(Z.ONE).longValueExact()))));
  }
}
