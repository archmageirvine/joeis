package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A347042 Number of divisors d &gt; 1 of n such that bigomega(d) divides bigomega(n), where bigomega = A001222.
 * @author Gregory Morse
 */
public class A347042 extends LambdaSequence {

  /** Construct the sequence. */
  public A347042() {
    super(1, A347042::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      d.compareTo(Z.ONE) > 0
      ? Z.valueOf(Functions.BIG_OMEGA.z(n).mod(Functions.BIG_OMEGA.z(d.longValueExact()))
      .compareTo(Z.ZERO) == 0
      ? 1
      : 0)
      : Z.ZERO);
  }
}
