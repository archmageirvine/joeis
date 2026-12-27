package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A288854 The unique longest sequence of squares where each number (after the first) is obtained by prefixing a single digit to its predecessor.
 * @author Georg Fischer, Gregory Morse
 */
public class A288854 extends FiniteSequence {

  private static boolean isChain(final int square, final int place) {
    int m = place;
    for (int k = 1; k < 5; ++k) {
      final int suffix = square % m;
      m /= 10;
      final int r = (int) Math.sqrt(suffix);
      if (suffix < m || r * r != suffix) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A288854() {
    super(1, FINITE, new Z[0]);
    // Find the unique chain of length five by its largest square.
    for (int n = 100; ; ++n) {
      final int square = n * n;
      int place = 1;
      while (place <= square / 10) {
        place *= 10;
      }
      if (isChain(square, place)) {
        for (int m = place / 1000; m <= place; m *= 10) {
          add(Z.valueOf(square % m));
        }
        add(Z.valueOf(square));
        break;
      }
    }
  }
}
