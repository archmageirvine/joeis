package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A325470 a(n) is the sum of divisors d of n such that d divides sigma(d).
 * @author Gregory Morse
 */
public class A325470 extends LambdaSequence {

  /** Construct the sequence. */
  public A325470() {
    super(1, A325470::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.SIGMA.z(Math.toIntExact(1), d).mod(d)
      .compareTo(Z.ZERO) == 0
      ? d
      : Z.ZERO);
  }
}
