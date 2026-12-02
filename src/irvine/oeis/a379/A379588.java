package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379588 Antidiagonal sums of the array A379587.
 * @author Gregory Morse
 */
public class A379588 extends LambdaSequence {

  /** Construct the sequence. */
  public A379588() {
    super(0, n -> {
      Z result = Z.ZERO;
      final long limit = (long) n + 2L;
      for (long k = 2L; k <= limit; ++k) {
        result = result.add(Z.valueOf(k).pow((long) n - k + 2L).subtract(1).pow(2L).divide(Z.valueOf(k).subtract(1)));
      }
      return result;
    });
  }
}
