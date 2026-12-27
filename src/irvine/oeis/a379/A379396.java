package irvine.oeis.a379;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A379396 Numbers that can be written in exactly one way as a sum of at most nine positive third powers.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A379396 extends FiniteSequence {

  /** Construct the sequence. */
  public A379396() {
    super(1, FINITE, new Z[0]);
    // For n >= 1240 Dickson gives eight or fewer positive cubes for n - k^3,
    // k = 1,...,10. No single representation with at most nine cubes can use all ten.
    final int[][] ways = new int[10][1240];
    ways[0][0] = 1;
    for (int k = 1; k * k * k < ways[0].length; ++k) {
      final int cube = k * k * k;
      for (int j = 1; j <= 9; ++j) {
        for (int n = cube; n < ways[j].length; ++n) {
          ways[j][n] += ways[j - 1][n - cube];
        }
      }
    }
    for (int n = 0; n < ways[0].length; ++n) {
      int count = 0;
      for (final int[] row : ways) {
        count += row[n];
      }
      if (count == 1) {
        add(Z.valueOf(n));
      }
    }
  }
}
