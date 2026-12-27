package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A108471 Smallest prime with a run of n strictly increasing digits.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A108471 extends FiniteSequence {

  private static long search(final long prefix, final int left, final int run, final int target, final boolean increasing) {
    if (left == 0) {
      return Z.valueOf(prefix).isPrime() ? prefix : 0;
    }
    for (int d = prefix == 0 ? 1 : 0; d < 10; ++d) {
      final boolean continues = increasing ? prefix % 10 < d : prefix % 10 > d;
      final int next = run >= target || continues ? run + 1 : 1;
      if (next + left > target) {
        final long p = search(10 * prefix + d, left - 1, next, target, increasing);
        if (p != 0) {
          return p;
        }
      }
    }
    return 0;
  }

  /**
   * Construct the sequence.
   * @param increasing direction of the run
   */
  protected A108471(final boolean increasing) {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 10; ++n) {
      long p = 0;
      for (int length = n; p == 0; ++length) {
        p = search(0, length, 0, n, increasing);
      }
      add(Z.valueOf(p));
    }
  }

  /** Construct the sequence. */
  public A108471() {
    this(true);
  }
}
