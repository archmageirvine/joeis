package irvine.oeis.a343;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343638 a(n) = (Sum of decimal digits of 3*n) / 3.
 * @author Gregory Morse
 */
public class A343638 extends LambdaSequence {

  /** Construct the sequence. */
  public A343638() {
    super(0, n -> {
      final Q value = new Q(Functions.DIGIT_SUM.z(10, Z.valueOf(3).multiply(n)), 3);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
