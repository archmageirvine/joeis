package irvine.oeis.a055;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A055100 In the game of backgammon, the number of blot hitting rolls when the blot is n points away, n=1,2,...,24.
 * @author Georg Fischer, Gregory Morse
 */
public class A055100 extends FiniteSequence {

  /** Construct the sequence. */
  public A055100() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 24; ++n) {
      int count = 0;
      for (int i = 1; i <= 6; ++i) {
        for (int j = 1; j <= 6; ++j) {
          if (n == i || n == j || n == i + j || (i == j && (n == 3 * i || n == 4 * i))) {
            ++count;
          }
        }
      }
      add(Z.valueOf(count));
    }
  }
}
