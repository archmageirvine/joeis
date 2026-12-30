package irvine.oeis.a197;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A197410 Product of cumulative sums of divisors of n.
 * @author Gregory Morse
 */
public class A197410 extends LambdaSequence {

  /** Construct the sequence. */
  public A197410() {
    super(1, n -> {
      Z sum = Z.ZERO;
      Z prod = Z.ONE;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        sum = sum.add(d);
        prod = prod.multiply(sum);
      }
      return prod;
    });
  }
}
