package irvine.oeis.a317;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A317508 Number of ways to split the integer partition with Heinz number n into consecutive subsequences with weakly decreasing sums.
 * @author Gregory Morse
 */
public class A317508 extends HeinzWords {

  /** Construct the sequence. */
  public A317508() {
    super(p -> count(p, 0, Long.MAX_VALUE));
  }

  private static Z count(final int[] p, final int start, final long max) {
    return count(p, start, max, new HashMap<>());
  }

  private static Z count(final int[] p, final int start, final long max, final Map<String, Z> cache) {
    if (start == p.length) {
      return Z.ONE;
    }
    final String key = start + ":" + max;
    final Z cached = cache.get(key);
    if (cached != null) {
      return cached;
    }
    Z total = Z.ZERO;
    long sum = 0;
    for (int k = start; k < p.length; ++k) {
      sum += p[k];
      if (sum > max) {
        break;
      }
      total = total.add(count(p, k + 1, sum, cache));
    }
    cache.put(key, total);
    return total;
  }
}
