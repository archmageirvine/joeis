package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A237766 Least initial number of n consecutive integers that are not divisible by any of their nonzero digits.
 * @author Georg Fischer, Gregory Morse
 */
public class A237766 extends FiniteSequence {

  private static boolean is(final int n) {
    for (int m = n; m != 0; m /= 10) {
      final int d = m % 10;
      if (d != 0 && n % d == 0) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A237766() {
    super(1, FINITE, new Z[0]);
    // Every six successive numbers include one ending in 1, 2 or 5.
    int run = 0;
    int best = 0;
    for (int n = 1; best < 5; ++n) {
      run = is(n) ? run + 1 : 0;
      if (run > best) {
        best = run;
        add(Z.valueOf(n + 1 - run));
      }
    }
  }
}
