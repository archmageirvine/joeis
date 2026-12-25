package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A327670 Sum of divisors of n that have an even number of distinct prime factors.
 * @author Gregory Morse
 */
public class A327670 extends LambdaSequence {

  /** Construct the sequence. */
  public A327670() {
    super(1, A327670::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.OMEGA.z(d.longValueExact()).mod(Z.TWO)
      .compareTo(Z.ZERO) == 0
      ? d
      : Z.ZERO);
  }
}
