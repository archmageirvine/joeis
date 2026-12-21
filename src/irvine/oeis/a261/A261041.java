package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A261041 Number of partitions of subsets of {1,...,n}, where consecutive integers are required to be in different parts.
 * @author Gregory Morse
 */
public class A261041 extends LambdaSequence {

  /** Construct the sequence. */
  public A261041() {
    super(0, n -> {
      Z sum = Z.ONE;
      for (long k = 1; k <= n; ++k) {
        sum = sum.add(Functions.BELL.z(k).multiply(Binomial.binomial(k + (n - k) / 2, k)));
      }
      return sum;
    });
  }
}
