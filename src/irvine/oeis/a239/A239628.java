package irvine.oeis.a239;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A239628 Factored over the Gaussian integers, the least positive number having n prime factors counted multiply, including units -1, i, and -i.
 * @author Gregory Morse
 */
public class A239628 extends LambdaSequence {

  /** Construct the sequence. */
  public A239628() {
    super(1, n -> {
      if (n == 1) {
        return Z.ONE;
      }
      Z best = Z.THREE.pow(n);
      for (long e = 1; e <= n / 2; ++e) {
        final long k = n - 2 * e - ((e & 3) == 0 ? 0 : 1);
        if (k >= 0) {
          best = best.min(Z.THREE.pow(k).shiftLeft(e));
        }
      }
      return best;
    });
  }
}
