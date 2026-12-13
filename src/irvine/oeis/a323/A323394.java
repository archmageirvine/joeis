package irvine.oeis.a323;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A323394 Carryless sum of divisors of n.
 * @author Gregory Morse
 */
public class A323394 extends LambdaSequence {

  private static Z sum(final long n) {
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      sum = CarrylessDigitArithmetic.add(10, sum, d);
    }
    return sum;
  }

  /** Construct the sequence. */
  public A323394() {
    super(1, A323394::sum);
  }
}
