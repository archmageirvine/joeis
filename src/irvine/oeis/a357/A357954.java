package irvine.oeis.a357;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A357954 Integers k that are periodic points for some iterations of k-&gt;A357143(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A357954 extends FiniteSequence {

  private static void collect(final Set<Z> sums, final long[] powers, final int digit, final int left, final long sum) {
    if (digit == 0) {
      if (sum != 0) {
        sums.add(Z.valueOf(sum));
      }
    } else {
      for (int count = 0; count <= left; ++count) {
        collect(sums, powers, digit - 1, left - count, sum + count * powers[digit]);
      }
    }
  }

  /** Construct the sequence. */
  public A357954() {
    super(1, FINITE, new int[0]);
    // The largest member of a cycle with d digits has 5^(d-1) <= d*4^d.
    Set<Z> points = new HashSet<>();
    final long[] powers = new long[5];
    for (int d = 1; LongUtils.pow(5, d - 1) <= d * LongUtils.pow(4, d); ++d) {
      for (int k = 1; k < powers.length; ++k) {
        powers[k] = LongUtils.pow(k, d);
      }
      collect(points, powers, 4, d, 0);
    }
    // Successive images of this finite closed set stabilize at the cycles.
    final A357143 map = new A357143();
    while (true) {
      final Set<Z> next = new HashSet<>();
      for (final Z n : points) {
        next.add(map.a(n));
      }
      if (next.size() == points.size()) {
        new TreeSet<>(next).forEach(this::add);
        return;
      }
      points = next;
    }
  }
}
