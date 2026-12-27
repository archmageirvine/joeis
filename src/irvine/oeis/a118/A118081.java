package irvine.oeis.a118;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A118081 Even numbers that can't be represented as the sum of two odd composite numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A118081 extends FiniteSequence {

  /** Construct the sequence. */
  public A118081() {
    super(1, FINITE, new Z[0]);
    // From 48 onward choose an odd multiple of 3 in 9,15,...,33
    // leaving a multiple of 5 at least 15.
    for (int n = 2; n < 48; n += 2) {
      boolean found = false;
      for (int k = 9; k <= n / 2; k += 2) {
        if (!Z.valueOf(k).isPrime() && !Z.valueOf(n - k).isPrime()) {
          found = true;
          break;
        }
      }
      if (!found) {
        add(Z.valueOf(n));
      }
    }
  }
}
