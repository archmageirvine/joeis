package irvine.oeis.a173;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A173440 Number of divisors d of number n such that sigma(d) does not divide sigma(n).
 * @author Gregory Morse
 */
public class A173440 extends LambdaSequence {

  /** Construct the sequence. */
  public A173440() {
    super(1, A173440::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      !(Functions.SIGMA.z(Math.toIntExact(1), Z.valueOf(n)).mod(Functions.SIGMA.z(Math.toIntExact(1), d))
      .compareTo(Z.ZERO) == 0)
      ? Z.ONE
      : Z.ZERO);
  }
}
