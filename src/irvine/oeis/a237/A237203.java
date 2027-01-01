package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A237203 Least positive integer k &lt; n/2 with phi(k)*phi(n-k) a square, or 0 if such a number k does not exist.
 * @author Gregory Morse
 */
public class A237203 extends LambdaSequence {

  /** Construct the sequence. */
  public A237203() {
    super(1, n -> {
      for (long k = 1; k < n - k; ++k) {
        if (Functions.PHI.z(k).multiply(Functions.PHI.z(n - k)).isSquare()) {
          return Z.valueOf(k);
        }
      }
      return Z.ZERO;
    });
  }
}
