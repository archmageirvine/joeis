package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A279857 Prime numbers p with the property that p is the sum of the squares of two or more distinct one-digit numbers.
 * @author Georg Fischer, Gregory Morse
 */
public class A279857 extends FiniteSequence {

  private static boolean[] sums() {
    final boolean[] possible = new boolean[286]; // 1 + 4 + ... + 81 = 285
    possible[0] = true;
    for (int k = 1; k <= 9; ++k) {
      for (int n = possible.length - 1; n >= k * k; --n) {
        possible[n] |= possible[n - k * k];
      }
    }
    return possible;
  }

  /** Construct the sequence. */
  public A279857() {
    super(1, FINITE, new Z[0]);
    final boolean[] possible = sums();
    for (int n = 2; n < possible.length; ++n) {
      if (possible[n] && Z.valueOf(n).isProbablePrime()) {
        add(Z.valueOf(n));
      }
    }
  }
}
