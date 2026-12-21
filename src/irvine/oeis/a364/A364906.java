package irvine.oeis.a364;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A364906 Number of ways to write A056239(n) as a nonnegative linear combination of the multiset of prime indices of n.
 * @author Gregory Morse
 */
public class A364906 extends HeinzWords {

  static Z[] ways(final int[] p, final int n) {
    final Z[] counts = new Z[n + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    for (final int v : p) {
      for (int k = v; k <= n; ++k) {
        counts[k] = counts[k].add(counts[k - v]);
      }
    }
    return counts;
  }

  /** Construct the sequence. */
  public A364906() {
    super(p -> {
      final int n = Arrays.stream(p).reduce(0, Math::addExact);
      return ways(p, n)[n];
    });
  }
}
