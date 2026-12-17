package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A168640 Largest prime with all digits distinct and not containing the digit n.
 * @author Georg Fischer
 */
public class A168640 extends FiniteSequence {

  private long search(final int used, final long n, final int left) {
    if (left == 0) {
      return Z.valueOf(n).isProbablePrime() ? n : 0;
    }
    for (int d = 9; d >= 0; --d) {
      if ((used & (1 << d)) == 0 && (d != 0 || n != 0)) {
        final long p = search(used | (1 << d), 10 * n + d, left - 1);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A168640() {
    super(0, FINITE, new Z[0]);
    for (int d = 0; d <= 9; ++d) {
      // If the nine remaining digits sum to a multiple of 3, start with eight.
      long p = 0;
      for (int k = d % 3 == 0 ? 8 : 9; p == 0 && k > 0; --k) {
        p = search(1 << d, 0, k);
      }
      add(Z.valueOf(p));
    }
  }
}
