package irvine.oeis.a345;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A345068 a(n) = Sum_{d|n, d&gt;1} d^floor(1/omega(d)).
 * @author Gregory Morse
 */
public class A345068 extends LambdaSequence {

  /** Construct the sequence. */
  public A345068() {
    super(1, A345068::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      d.compareTo(Z.ONE) > 0
      ? (Functions.OMEGA.z(d.longValueExact())
      .compareTo(Z.ONE) == 0
      ? d
      : Z.ONE)
      : Z.ZERO);
  }
}
