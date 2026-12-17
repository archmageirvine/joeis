package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A227378 Smallest number with n = sum of distinct digits in decimal representation, cf. A217928.
 * @author Georg Fischer, Gregory Morse
 */
public class A227378 extends FiniteSequence {

  /** Construct the sequence. */
  public A227378() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 45; ++n) {
      int remaining = n;
      int value = 0;
      int place = 1;
      for (int digit = 9; remaining > 0; --digit) {
        final int d = Math.min(digit, remaining);
        value += place * d;
        remaining -= d;
        place *= 10;
      }
      add(Z.valueOf(value));
    }
  }
}
