package irvine.oeis.a000;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A000926 Euler's "numerus idoneus" (or "numeri idonei", or idoneal, or suitable, or convenient numbers).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A000926 extends FiniteSequence {

  // Rains' criterion: exclude n = ab + ac + bc with 0 < a < b < c.
  private static boolean isIdoneal(final int n) {
    for (int a = 1; 3 * a * a < n; ++a) {
      for (int b = a + 1; b * (b + 2 * a) < n; ++b) {
        if ((n - a * b) % (a + b) == 0) {
          return false;
        }
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A000926() {
    super(1, FINITE, new int[0]);
    // Generate the 65 known terms without assuming completeness.
    for (int n = 1; size() < 65; ++n) {
      if (isIdoneal(n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
