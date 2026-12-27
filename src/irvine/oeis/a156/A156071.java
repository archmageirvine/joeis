package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A156071 Concatenation chain arising in A156069.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A156071 extends FiniteSequence {

  private static int search(final int n, final int used, final int length) {
    if (length == 10) {
      return n;
    }
    for (int d = 1; d <= 9; ++d) {
      final int t = 10 * n + d;
      if ((used & (1 << d)) == 0 && t % length == 0) {
        final int result = search(t, used | (1 << d), length + 1);
        if (result != 0) {
          return result;
        }
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A156071() {
    super(1, FINITE, new Z[0]);
    final int t = search(0, 0, 1);
    for (int d = 100000000; d > 0; d /= 10) {
      add(Z.valueOf(t / d));
    }
  }
}
