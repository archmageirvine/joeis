package irvine.oeis.a229;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A229792 Numbers n with the property that there exists an m such that n is the sum of m distinct nonzero digits (with 1&lt;m&lt;10) in a unique way.
 * @author Georg Fischer, Gregory Morse
 */
public class A229792 extends FiniteSequence {

  /** Construct the sequence. */
  public A229792() {
    super(1, FINITE, new Z[0]);
    final int[][] ways = new int[10][46];
    ways[0][0] = 1;
    for (int d = 1; d <= 9; ++d) {
      for (int k = d; k > 0; --k) {
        for (int s = d; s <= 45; ++s) {
          ways[k][s] += ways[k - 1][s - d];
        }
      }
    }
    for (int s = 1; s <= 45; ++s) {
      for (int k = 2; k <= 9; ++k) {
        if (ways[k][s] == 1) {
          add(Z.valueOf(s));
          break;
        }
      }
    }
  }
}
