package irvine.oeis.a368;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A368216 Number of divisors of n that are antiharmonic numbers (A020487).
 * @author Gregory Morse
 */
public class A368216 extends LambdaSequence {

  /** Construct the sequence. */
  public A368216() {
    super(1, A368216::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.SIGMA.z(Math.toIntExact(2), d).mod(Functions.SIGMA.z(Math.toIntExact(1), d))
      .compareTo(Z.ZERO) == 0
      ? Z.ONE
      : Z.ZERO);
  }
}
