package irvine.oeis.a294;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A294887 Sum of nondeficient proper divisors of n.
 * @author Gregory Morse
 */
public class A294887 extends LambdaSequence {

  /** Construct the sequence. */
  public A294887() {
    super(1, A294887::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d ->
      Z.valueOf(d.compareTo(Z.valueOf(n)) < 0
      ? 1
      : 0)
      .multiply(Z.valueOf(Functions.SIGMA.z(1, d)
      .compareTo(Z.TWO.multiply(d)) >= 0
      ? 1
      : 0))
      .multiply(d));
  }
}
