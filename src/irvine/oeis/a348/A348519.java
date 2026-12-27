package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A348519 Tetraphobe or 4-phobe numbers: integers that are not tetraphile numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A348519 extends FiniteSequence {

  private static boolean phile(final int n, final int k, final int min) {
    if (k == 1) {
      return n >= min;
    }
    // Divide the chain by its first member d, then remove the 1.
    for (int d = min; d * ((1 << k) - 1) <= n; ++d) {
      if (n % d == 0 && phile(n / d - 1, k - 1, 2)) {
        return true;
      }
    }
    return false;
  }

  protected A348519(final int length) {
    super(1, FINITE, new int[0]);
    // Once [limit, 2*limit) is covered, double a chain for each even
    // number, or prepend 1 to a doubled shorter chain for each odd one.
    int limit = 1;
    for (int k = 2; k <= length; ++k) {
      for (int n = 1; n < 2 * limit; ++n) {
        if (!phile(n, k, 1)) {
          limit = Math.max(limit, n + 1);
          if (k == length) {
            add(Z.valueOf(n));
          }
        }
      }
    }
  }

  /** Construct the sequence. */
  public A348519() {
    this(4);
  }
}
