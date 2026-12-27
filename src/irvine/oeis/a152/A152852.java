package irvine.oeis.a152;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A152852 Numbers with all different digits such that each digit leaves the same nonzero remainder when each is divided into the number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A152852 extends FiniteSequence {

  private static boolean matches(final int n, final int r) {
    for (int m = n; m > 0; m /= 10) {
      if (n % (m % 10) != r) {
        return false;
      }
    }
    return r != 0;
  }

  /** Construct the sequence. */
  public A152852() {
    super(1, FINITE, new Z[0]);
    // Digits 0 and 1 are impossible. Generate the others breadth first.
    final Queue<Integer> queue = new ArrayDeque<>();
    queue.add(0);
    while (!queue.isEmpty()) {
      final int n = queue.remove();
      final int mask = Functions.SYNDROME.i(n);
      for (int d = 2; d <= 9; ++d) {
        if ((mask & (1 << d)) == 0) {
          final int k = 10 * n + d;
          queue.add(k);
          if (matches(k, k % d)) {
            add(Z.valueOf(k));
          }
        }
      }
    }
  }
}
