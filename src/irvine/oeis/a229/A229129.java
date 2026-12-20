package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A229129 Digital clock palindromic semiprimes.
 * @author Georg Fischer
 */
public class A229129 extends FiniteSequence {

  /** Construct the sequence. */
  public A229129() {
    super(1, FINITE, new Z[0]);
    for (int h = 0; h < 24; ++h) {
      for (int m = 0; m < 60; ++m) {
        final int time = 100 * h + m;
        if (time > 1 && Functions.REVERSE.i(time) == time && Functions.BIG_OMEGA.i(time) == 2) {
          add(Z.valueOf(time));
        }
      }
    }
  }
}
