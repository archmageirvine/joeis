package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A274601 a(n) = 2*3^(s-1) - n, where s is the number of trits of n in balanced ternary form.
 * @author Gregory Morse
 */
public class A274601 extends LambdaSequence {

  /** Construct the sequence. */
  public A274601() {
    super(1, n -> {
      final Q value = new Q(Z.TWO).multiply(new Q(Z.THREE).pow(Functions.DIGIT_LENGTH.i(3, Z.TWO
        .multiply(n).subtract(1)) - 1)).subtract(n);
      if (!value.isInteger()) {
        throw new ArithmeticException("Nonintegral coefficient");
      }
      return value.num();
    });
  }
}
