package irvine.oeis.a355;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A355382 Number of divisors d of n such that bigomega(d) = omega(n).
 * @author Gregory Morse
 */
public class A355382 extends LambdaSequence {

  /** Construct the sequence. */
  public A355382() {
    super(1, A355382::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.BIG_OMEGA.z(d.longValueExact())
      .compareTo(Functions.OMEGA.z(n)) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
