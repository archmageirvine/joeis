package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A330348 a(n) is the number of divisors of n whose last digit equals the last digit of n.
 * @author Gregory Morse
 */
public class A330348 extends LambdaSequence {

  /** Construct the sequence. */
  public A330348() {
    super(1, A330348::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      d.subtract(Z.valueOf(n)).mod(Z.valueOf(10))
      .compareTo(Z.ZERO) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
