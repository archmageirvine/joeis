package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261315 Number of n-digit positive numbers whose digits occur with equal frequency.
 * @author Gregory Morse
 */
public class A261315 extends LambdaSequence {

  /** Construct the sequence. */
  public A261315() {
    super(1, A261315::count);
  }

  private static Z count(final long n) {
    final Z total = Functions.FACTORIAL.z(n);
    Z count = Z.ZERO;
    for (int j = 1; j <= 10; ++j) {
      if (n % j == 0) {
        count = count.add(total.divide(Functions.FACTORIAL.z(n / j).pow(j)).multiply(Binomial.binomial(10, j)));
      }
    }
    return count.multiply(9).divide(10);
  }
}
