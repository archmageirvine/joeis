package irvine.oeis.a055;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A055213 Number of n-piece positions at checkers, for n=1 ... 24.
 * @author Georg Fischer
 */
public class A055213 extends FiniteSequence {

  /** Construct the sequence. */
  public A055213() {
    super(1, FINITE, new Z[0]);
    final Z[][] ways = new Z[13][13];
    for (int i = 0; i <= 12; ++i) {
      Arrays.fill(ways[i], Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    // On the promotion row of a color only its kings can be placed.
    for (int square = 0; square < 32; ++square) {
      for (int red = 12; red >= 0; --red) {
        for (int black = 12; black >= 0; --black) {
          if (red > 0) {
            ways[red][black] = ways[red][black].add(ways[red - 1][black].multiply(square < 4 ? 1 : 2));
          }
          if (black > 0) {
            ways[red][black] = ways[red][black].add(ways[red][black - 1].multiply(square >= 28 ? 1 : 2));
          }
        }
      }
    }
    for (int n = 1; n <= 24; ++n) {
      Z sum = Z.ZERO;
      for (int k = Math.max(0, n - 12); k <= Math.min(n, 12); ++k) {
        sum = sum.add(ways[k][n - k]);
      }
      add(sum);
    }
  }
}
