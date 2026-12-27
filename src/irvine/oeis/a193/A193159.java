package irvine.oeis.a193;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A193159 Numbers having in binary representation longest palindromic subwords not longer than 3.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A193159 extends FiniteSequence {

  /** Construct the sequence. */
  public A193159() {
    super(1, FINITE, new Z[0]);
    final ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.add(1);
    while (!queue.isEmpty()) {
      final int n = queue.remove();
      add(Z.valueOf(n));
      for (int t = 2 * n; t <= 2 * n + 1; ++t) {
        // Any longer palindrome contains one of length 4 or 5.
        if ((t < 8 || Integer.reverse(t) >>> 28 != (t & 15)) && (t < 16 || Integer.reverse(t) >>> 27 != (t & 31))) {
          queue.add(t);
        }
      }
    }
  }
}
