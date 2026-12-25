package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A129292 Number of divisors of n^4 - 1 that are not greater than n.
 * @author Gregory Morse
 */
public class A129292 extends LambdaSequence {

  /** Construct the sequence. */
  public A129292() {
    super(1, A129292::compute);
  }

  private static Z compute(final long n) {
    return n == 1
      ? Z.ONE
      : DivisorAggregate.sum(Z.valueOf(n)
      .pow(4)
      .subtract(Z.ONE), d ->
      Z.valueOf(d.compareTo(Z.valueOf(n)) <= 0
      ? 1
      : 0));
  }
}
