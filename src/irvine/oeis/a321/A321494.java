package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A321494 Numbers k such that k and k+1 have at least 4 but not both exactly 4 distinct prime factors.
 * @author Gregory Morse
 */
public class A321494 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A321494() {
    super(1, 1, n -> {
      final int a = Functions.OMEGA.i(n);
      if (a < 4) {
        return false;
      }
      final int b = Functions.OMEGA.i(n + 1);
      return b >= 4 && a + b > 8;
    });
  }
}
