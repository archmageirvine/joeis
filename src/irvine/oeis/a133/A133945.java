package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133945 Sum phi(k), where the sum is over the integers k which are the "isolated divisors" of n and phi(k) is the Euler totient function (phi(k) = A000010(k)). A positive divisor, k, of n is isolated if neither (k-1) nor (k+1) divides n.
 * @author Gregory Morse
 */
public class A133945 extends LambdaSequence {

  /** Construct the sequence. */
  public A133945() {
    super(1, A133945::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      (d.compareTo(Z.ONE) == 0 || Z.valueOf(n).mod(d.subtract(Z.ONE))
      .compareTo(Z.ZERO) != 0) && Z.valueOf(n).mod(d.add(Z.ONE))
      .compareTo(Z.ZERO) != 0
      ? Functions.PHI.z(d.longValueExact())
      : Z.ZERO);
  }
}
