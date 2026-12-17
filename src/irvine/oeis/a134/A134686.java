package irvine.oeis.a134;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A134686 Number of social welfare functions according to the definition given by Kim and Roush for m=n, where m = number of persons and n = number of alternatives.
 * @author Georg Fischer, Gregory Morse
 */
public class A134686 extends LambdaSequence {

  /** Construct the sequence. */
  public A134686() {
    super(1, n -> {
      final Z exponent = Functions.FACTORIAL.z(n).multiply(n);
      Z sum = Z.ZERO;
      for (long k = 1; k <= n; ++k) {
        sum = sum.add(Functions.STIRLING2.z(n, k).multiply(Functions.FACTORIAL.z(k)).pow(exponent));
      }
      return sum;
    });
  }
}
