package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A361687 The number of divisors of 2*n^2 which are &lt;=n.
 * @author Gregory Morse
 */
public class A361687 extends LambdaSequence {

  /** Construct the sequence. */
  public A361687() {
    super(1, A361687::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.TWO.multiply(Z.valueOf(n)
      .square()), d ->
      Z.valueOf(d.compareTo(Z.valueOf(n)) <= 0
      ? 1
      : 0));
  }
}
