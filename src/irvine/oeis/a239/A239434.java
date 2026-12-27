package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A239434 Number of nonnegative integer solutions to the equation x^2 - 25*y^2 = n.
 * @author Gregory Morse
 */
public class A239434 extends LambdaSequence {

  /** Construct the sequence. */
  public A239434() {
    super(1, A239434::compute);
  }

  private static Z compute(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), f ->
      Z.valueOf(f.square()
      .compareTo(Z.valueOf(n)) <= 0 && Z.valueOf(n)
      .subtract(f.square()).mod(Z.TEN
      .multiply(f))
      .compareTo(Z.ZERO) == 0
      ? 1
      : 0));
  }
}
