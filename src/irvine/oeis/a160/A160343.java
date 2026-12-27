package irvine.oeis.a160;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A160343 Numbers k such that the two closest numbers above and below k, which are in A010784 and which have no common digit with k, have the same distance to k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A160343 extends FiniteSequence {

  private static long search(final TreeSet<Z> solutions, final int mask, final int used, final long n, final int length, final long prev) {
    if (length == 0) {
      if (prev >= 0 && ((prev + n) & 1) == 0 && Functions.SYNDROME.i((prev + n) / 2) == mask) {
        solutions.add(Z.valueOf((prev + n) / 2));
      }
      return n;
    }
    long last = prev;
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0) {
        last = search(solutions, mask, used | (1 << d), 10 * n + d, length - 1, last);
      }
    }
    return last;
  }

  /** Construct the sequence. */
  public A160343() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> solutions = new TreeSet<>();
    // For each possible digit set of k, visit the allowed neighbors in order.
    for (int mask = 1; mask < 1023; ++mask) {
      long prev = (mask & 1) == 0 ? 0 : -1;
      for (int length = 1; length <= 10 - Integer.bitCount(mask); ++length) {
        prev = search(solutions, mask, mask, 0, length, prev);
      }
    }
    solutions.forEach(this::add);
  }
}
