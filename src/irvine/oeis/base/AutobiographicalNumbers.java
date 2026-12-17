package irvine.oeis.base;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Periodic points of the map listing counts followed by digits in increasing order.
 * @author Gregory Morse
 */
public class AutobiographicalNumbers extends FiniteSequence {

  private static String describe(final int[] counts) {
    final StringBuilder sb = new StringBuilder();
    for (int d = 0; d < counts.length; ++d) {
      if (counts[d] > 0) {
        sb.append(Integer.toString(counts[d], counts.length)).append(d);
      }
    }
    return sb.toString();
  }

  private static String step(final String s, final int base) {
    final int[] counts = new int[base];
    for (int k = 0; k < s.length(); ++k) {
      ++counts[s.charAt(k) - '0'];
    }
    return describe(counts);
  }

  private static Set<String> candidates(final int base) {
    final Set<String> res = new HashSet<>();
    // The set of digits cannot shrink, so it is constant along a cycle.
    // For s distinct digits and maximum length L, each extra count digit
    // costs at least base-1 occurrences beyond the first of its kind.
    // Thus L <= 2s + (L-s)/(base-1).
    for (int n = 2; n <= 2 * base + base / (base - 2); ++n) {
      final IntegerPartition parts = new IntegerPartition(n);
      int[] p;
      while ((p = parts.next()) != null) {
        final int s = p.length;
        if (s > base || n < 2 * s || n > 2 * s + s / (base - 2)) {
          continue;
        }
        // The histogram after one step depends only on the multiset
        // of counts and the support, not on their assignment to digits.
        final int[] freq = new int[base];
        int required = 0;
        for (int v : p) {
          do {
            ++freq[v % base];
            required |= 1 << (v % base);
            v /= base;
          } while (v != 0);
        }
        for (int mask = required; mask < 1 << base; mask = (mask + 1) | required) {
          if (Integer.bitCount(mask) == s) {
            final int[] counts = freq.clone();
            for (int d = 0; d < base; ++d) {
              counts[d] += (mask >> d) & 1;
            }
            res.add(describe(counts));
          }
        }
      }
    }
    return res;
  }

  private static Set<Z> periodic(final int base, final boolean fixed) {
    if (base < 3 || base > 10) {
      throw new IllegalArgumentException();
    }
    final Set<String> terms = candidates(base);
    // Iteratively remove points without a predecessor in the candidate set.
    final Set<String> image = new HashSet<>();
    do {
      image.clear();
      for (final String s : terms) {
        image.add(step(s, base));
      }
    } while (terms.retainAll(image));
    final Set<Z> res = new TreeSet<>();
    for (final String s : terms) {
      if (!fixed || s.equals(step(s, base))) {
        res.add(new Z(s));
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param base digit base (3 through 10)
   * @param fixed restrict to fixed points
   */
  protected AutobiographicalNumbers(final int base, final boolean fixed) {
    super(1, FINITE, periodic(base, fixed).toArray(new Z[0]));
  }
}
