package irvine.oeis.a247;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A247334 Highly abundant numbers which are not abundant.
 * @author Georg Fischer, Gregory Morse
 */
public class A247334 extends FiniteSequence {

  /** Construct the sequence. */
  public A247334() {
    super(1, FINITE, new Z[0]);
    // By Fischer, highly abundant numbers above 20 are multiples of 6.
    int max = 0;
    for (int n = 1; n <= 20; ++n) {
      final int sigma = Functions.SIGMA1.i(n);
      if (sigma > max) {
        max = sigma;
        if (sigma <= 2 * n) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
