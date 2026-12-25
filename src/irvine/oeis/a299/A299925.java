package irvine.oeis.a299;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A299925 Number of chains in Young's lattice from () to the partition with Heinz number n.
 * @author Gregory Morse
 */
public class A299925 extends HeinzWords {

  /** Construct the sequence. */
  public A299925() {
    super(A299925::chains);
  }

  private static Z chains(final int[] p, final Map<String, Z> cache) {
    final String key = Arrays.toString(p);
    final Z cached = cache.get(key);
    if (cached != null) {
      return cached;
    }
    final Z count = p.length == 0 ? Z.ONE : subpartitions(p, new int[p.length], 0, p[0], cache);
    cache.put(key, count);
    return count;
  }

  private static Z subpartitions(final int[] p, final int[] q, final int k, final int max, final Map<String, Z> cache) {
    if (k == q.length) {
      return Arrays.equals(p, q) ? Z.ZERO : chains(q, cache);
    }
    Z result = chains(Arrays.copyOf(q, k), cache);
    for (int part = 1; part <= Math.min(p[k], max); ++part) {
      q[k] = part;
      result = result.add(subpartitions(p, q, k + 1, part, cache));
    }
    return result;
  }

  private static Z chains(final int[] p) {
    return chains(p, new HashMap<>());
  }
}
