package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A093318 a(n) = number of positive divisors k of n where mu(k) = 1 and mu(n/k) = -1.
 * @author Gregory Morse
 */
public class A093318 extends LambdaSequence {

  /** Construct the sequence. */
  public A093318() {
    super(1, A093318::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(Z.ONE.compareTo(Functions.MOBIUS.z(d.longValueExact())) == 0 && Z.NEG_ONE.compareTo(Functions.MOBIUS.z(Z.valueOf(n)
      .divide(d).longValueExact())) == 0
      ? 1
      : 0));
  }
}
