package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A321495 Numbers k such that k and k+1 have at least 5 but not both exactly 5 distinct prime factors.
 * @author Gregory Morse
 */
public class A321495 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A321495() {
    super(1, 1, n -> {
      final int a = Functions.OMEGA.i(n);
      if (a < 5) {
        return false;
      }
      final int b = Functions.OMEGA.i(n + 1);
      return b >= 5 && a + b > 10;
    });
  }
}
