package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A258064 Number of hands of n points in Spanish dominoes.
 * @author Georg Fischer, Gregory Morse
 */
public class A258064 extends FiniteSequence {

  /** Construct the sequence. */
  public A258064() {
    super(15, FINITE, new Z[0]);
    final int[][] count = new int[8][70];
    count[0][0] = 1;
    for (int a = 0; a <= 6; ++a) {
      for (int b = 0; b <= a; ++b) {
        for (int k = 7; k > 0; --k) {
          for (int n = a + b; n < count[k].length; ++n) {
            count[k][n] += count[k - 1][n - a - b];
          }
        }
      }
    }
    for (int n = 15; n <= 69; ++n) {
      add(Z.valueOf(count[7][n]));
    }
  }
}
