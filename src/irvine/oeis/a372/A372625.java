package irvine.oeis.a372;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A372625 Expansion of Sum_{k&gt;=1} k^2 * x^(k^2) / (1 + x^k).
 * @author Gregory Morse
 */
public class A372625 extends LambdaSequence {

  /** Construct the sequence. */
  public A372625() {
    super(1, A372625::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.integer(DivisorAggregate.sumQ(Z.valueOf(n), d ->
      d.square()
      .compareTo(Z.valueOf(n)) <= 0
      ? new Q(Z.NEG_ONE)
      .pow(d.add(Z.valueOf(n)
      .divide(d)).longValueExact())
      .multiply(new Q(d.square()))
      : new Q(Z.ZERO)));
  }
}
