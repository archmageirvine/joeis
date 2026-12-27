package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A099031 Number of patterns of n-rows in 12-tone music.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A099031 extends FiniteSequence {

  private static long falling(final int n, final int k) {
    long product = 1;
    for (int j = 0; j < k; ++j) {
      product *= n - j;
    }
    return product;
  }

  /** Construct the sequence. */
  public A099031() {
    super(2, FINITE, new Z[0]);
    // Burnside for the 24 pitch symmetries, with or without reversal.
    for (int n = 2; n <= 12; ++n) {
      // Without reversal only the identity and the 6 vertex reflections can fix a row.
      long fixed = falling(12, n) + 6 * falling(2, n);
      // Reversing pairs positions: the half-turn and 6 edge reflections have 6
      // transpositions each; a vertex reflection has 5 and two fixed points.
      final int k = n / 2;
      if ((n & 1) == 0) {
        fixed += (7 * falling(6, k) + 6 * falling(5, k)) << k;
      } else {
        fixed += (12 * falling(5, k)) << k;
      }
      add(Z.valueOf(fixed / 48));
    }
  }
}
