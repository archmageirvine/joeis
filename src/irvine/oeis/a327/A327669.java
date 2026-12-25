package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A327669 Sum of divisors of n that have an odd number of distinct prime factors.
 * @author Gregory Morse
 */
public class A327669 extends LambdaSequence {

  /** Construct the sequence. */
  public A327669() {
    super(1, A327669::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Functions.OMEGA.z(d.longValueExact()).mod(Z.TWO)
      .compareTo(Z.ZERO) != 0
      ? d
      : Z.ZERO);
  }
}
