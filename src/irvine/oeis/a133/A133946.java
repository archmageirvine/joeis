package irvine.oeis.a133;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A133946 a(n) = Sum phi(k), where the sum is over the integers k which are the "non-isolated divisors" of 2n and phi(k) is the Euler totient function (phi(k) = A000010(k)). A positive divisor k of n is non-isolated if k-1 and/ or k+1 also divides n.
 * @author Gregory Morse
 */
public class A133946 extends LambdaSequence {

  /** Construct the sequence. */
  public A133946() {
    super(1, A133946::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)), d ->
      d.compareTo(Z.ONE) > 0 && Z.TWO.multiply(Z.valueOf(n)).mod(d.subtract(Z.ONE))
      .compareTo(Z.ZERO) == 0 || Z.TWO.multiply(Z.valueOf(n)).mod(d.add(Z.ONE))
      .compareTo(Z.ZERO) == 0
      ? Functions.PHI.z(d.longValueExact())
      : Z.ZERO);
  }
}
