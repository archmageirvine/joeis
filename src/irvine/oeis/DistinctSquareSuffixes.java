package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

/**
 * Counts of distinct-digit suffixes of squares in bases 2 through 10.
 * @author Gregory Morse
 */
public class DistinctSquareSuffixes extends FiniteSequence {

  // Lift a root one digit at a time. The carry is floor(root^2 / place);
  // keeping it separately avoids overflow when the root has ten digits.
  private static void lift(final Set<Long> suffixes, final int base, final int n, final long place, final long root, final long carry, final long suffix, final int used) {
    for (long d = 0; d < base; ++d) {
      final long t = carry + d * (2 * root + d * place);
      final int digit = (int) (t % base);
      if ((used & (1 << digit)) == 0) {
        final long s = suffix + place * digit;
        if (n == 1) {
          suffixes.add(s);
        } else {
          lift(suffixes, base, n - 1, place * base, root + d * place, t / base, s, used | (1 << digit));
        }
      }
    }
  }

  private static int[] counts(final int base, final boolean nonzero) {
    if (base < 2 || base > 10) {
      throw new IllegalArgumentException();
    }
    final int[] res = new int[nonzero ? base - 1 : base];
    for (int k = 0; k < res.length; ++k) {
      final Set<Long> suffixes = new HashSet<>();
      lift(suffixes, base, k + 1, 1, 0, 0, 0, nonzero ? 1 : 0);
      res[k] = suffixes.size();
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param base radix
   * @param nonzero exclude zero from the suffix
   */
  public DistinctSquareSuffixes(final int base, final boolean nonzero) {
    super(1, FINITE, counts(base, nonzero));
  }
}
