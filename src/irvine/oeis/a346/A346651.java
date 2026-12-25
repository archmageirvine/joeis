package irvine.oeis.a346;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A346651 a(n) is the number of divisors of A139245(n) ending with 2.
 * @author Gregory Morse
 */
public class A346651 extends LambdaSequence {

  /** Construct the sequence. */
  public A346651() {
    super(1, A346651::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(20)
      .multiply(Z.valueOf(n))
      .subtract(Z.valueOf(16)), d ->
      Z.valueOf(d.mod(Z.valueOf(10))
      .compareTo(Z.TWO) == 0
      ? 1
      : 0));
  }
}
