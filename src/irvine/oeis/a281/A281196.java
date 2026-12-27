package irvine.oeis.a281;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A281196 Number of n such that A247600(n) = 5.
 * @author Georg Fischer, Gregory Morse
 */
public class A281196 extends FiniteSequence {

  /** Construct the sequence. */
  public A281196() {
    super(1, FINITE, new Z[0]);
    // For n > 106, pi(5n) < 1.25506*5n/log(5n) < n+5.
    for (int n = 1; n <= 106; ++n) {
      for (int m = 1; m <= 5; ++m) {
        if (Functions.PRIME_PI.i(m * n) == m + n) {
          if (m == 5) {
            add(Z.valueOf(n));
          }
          break;
        }
      }
    }
  }
}
