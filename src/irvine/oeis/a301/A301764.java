package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A301764 Number of ways to choose a constant rooted partition of each part in a constant rooted partition of n such that the flattened sequence is also constant.
 * @author Gregory Morse
 */
public class A301764 extends LambdaSequence {

  /** Construct the sequence. */
  public A301764() {
    super(1, A301764::compute);
  }

  private static Z compute(final long n) {
    return n == 1
      ? Z.ONE
      : DivisorAggregate.sum(Z.valueOf(n)
      .subtract(Z.ONE), d ->
      d.compareTo(Z.ONE) == 0
      ? Z.ONE
      : Functions.SIGMA.z(0, d.subtract(Z.ONE)));
  }
}
