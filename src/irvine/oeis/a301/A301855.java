package irvine.oeis.a301;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A301855 Number of divisors d|n such that no other divisor of n has the same Heinz weight A056239(d).
 * @author Gregory Morse
 */
public class A301855 extends HeinzWords {

  /** Construct the sequence. */
  public A301855() {
    super(A301855::unique);
  }

  private static Z unique(final int[] p) {
    Map<Long, Integer> counts = new HashMap<>();
    counts.put(0L, 1);
    for (int k = 0; k < p.length;) {
      int j = k + 1;
      while (j < p.length && p[j] == p[k]) {
        ++j;
      }
      final int part = p[k];
      final int multiplicity = j - k;
      final Map<Long, Integer> next = new HashMap<>();
      counts.forEach((s, count) -> {
        for (int c = 0; c <= multiplicity; ++c) {
          next.merge(s + (long) c * part, count, (a, b) -> Math.min(2, a + b));
        }
      });
      counts = next;
      k = j;
    }
    return Z.valueOf(counts.values().stream().filter(c -> c == 1).count());
  }
}
