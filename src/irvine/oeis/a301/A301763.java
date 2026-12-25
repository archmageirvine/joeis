package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A301763 Number of ways to choose a constant rooted partition of each part in a constant rooted partition of n.
 * @author Gregory Morse
 */
public class A301763 extends LambdaSequence {

  /** Construct the sequence. */
  public A301763() {
    super(1, A301763::compute);
  }

  private static Z compute(final long n) {
    return n == 1
      ? Z.ONE
      : DivisorAggregate.sum(Z.valueOf(n)
      .subtract(Z.ONE), d ->
      d.compareTo(Z.valueOf(n)
      .subtract(Z.ONE)) == 0
      ? Z.ONE
      : Functions.SIGMA.z(0, Z.valueOf(n)
      .subtract(Z.ONE)
      .divide(d)
      .subtract(Z.ONE))
      .pow(d.longValueExact()));
  }
}
