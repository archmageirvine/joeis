package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133944 Sum mu(k), where the sum is over the integers k which are the "non-isolated divisors" of n and mu(k) is the Moebius function (mu(k) = A008683(k)). A positive divisor, k, of n is non-isolated if (k-1) or (k+1) also divides n.
 * @author Gregory Morse
 */
public class A133944 extends LambdaSequence {

  /** Construct the sequence. */
  public A133944() {
    super(1, A133944::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf((Z.ONE.compareTo(d) == 0
      ? Z.valueOf(n).mod(Z.TWO).isZero()
      : !(!Z.valueOf(n).mod(d.subtract(Z.ONE)).isZero() && !Z.valueOf(n).mod(d.add(Z.ONE)).isZero()))
      ? 1
      : 0)
      .multiply(Functions.MOBIUS.z(d.longValueExact())));
  }
}
