package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A163822 Number of divisors d of 2n such that gcd(d-1,2n/d-1) = 1.
 * @author Gregory Morse
 */
public class A163822 extends LambdaSequence {

  /** Construct the sequence. */
  public A163822() {
    super(1, A163822::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)), d ->
      d.subtract(Z.ONE).gcd(Z.TWO.multiply(Z.valueOf(n))
      .divide(d)
      .subtract(Z.ONE))
      .compareTo(Z.ONE) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
