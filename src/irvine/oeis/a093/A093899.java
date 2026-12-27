package irvine.oeis.a093;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A093899 Triangle read by rows, consisting of distinct positive integers such that the absolute difference of (horizontally or vertically) adjacent numbers is a (least possible) distinct prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A093899 extends FiniteSequence {

  // Minimize both the smaller and the larger difference, irrespective of
  // orientation. At an edge use the same neighbor twice.
  private static int choose(final int x, final int y, final BitSet used, final BitSet primes) {
    int lo = Integer.MAX_VALUE;
    int hi = Integer.MAX_VALUE;
    int best = 0;
    for (int t = 1; t - Math.max(x, y) <= lo; ++t) {
      if (!used.get(t)) {
        final int a = Math.abs(x - t);
        final int b = Math.abs(y - t);
        if ((x == y || a != b) && !primes.get(a) && !primes.get(b) && Z.valueOf(a).isPrime() && Z.valueOf(b).isPrime()) {
          final int u = Math.min(a, b);
          final int v = Math.max(a, b);
          if (u < lo || v < hi) {
            lo = Math.min(lo, u);
            hi = Math.min(hi, v);
            best = u == lo && v == hi ? t : 0;
          }
        }
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A093899() {
    super(1, FINITE, new Z[0]);
    add(Z.ONE);
    final BitSet used = new BitSet();
    used.set(1);
    final BitSet primes = new BitSet();
    for (int n = 2; ; ++n) {
      for (int k = 1; k <= n; ++k) {
        final int left = k == 1 ? 0 : a(size()).intValueExact();
        final int above = k == n ? 0 : a(size() + 2 - n).intValueExact();
        final int t = choose(left == 0 ? above : left, above == 0 ? left : above, used, primes);
        if (t == 0) {
          return;
        }
        add(Z.valueOf(t));
        used.set(t);
        if (left != 0) {
          primes.set(Math.abs(t - left));
        }
        if (above != 0) {
          primes.set(Math.abs(t - above));
        }
      }
    }
  }
}
