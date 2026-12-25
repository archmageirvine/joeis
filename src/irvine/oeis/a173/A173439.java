package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A173439 Number of divisors d of number n such that sigma(d) divides sigma(n).
 * @author Gregory Morse
 */
public class A173439 extends LambdaSequence {

  /** Construct the sequence. */
  public A173439() {
    super(1, A173439::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.SIGMA.z(Math.toIntExact(1), Z.valueOf(n)).mod(Functions.SIGMA.z(Math.toIntExact(1), d))
      .compareTo(Z.ZERO) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
