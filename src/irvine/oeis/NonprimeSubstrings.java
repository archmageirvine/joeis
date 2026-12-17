package irvine.oeis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;

/**
 * Positive integers with a prescribed number of nonprime decimal substrings.
 * Substrings are counted with multiplicity and leading zeros make them nonprime.
 * @author Gregory Morse
 */
public class NonprimeSubstrings extends FiniteSequence {

  /** Require as many nonprime substrings as digits. */
  protected static final int DIGITS = -1;

  private static void search(final Fast prime, final List<Z> terms, final int target, final long prefix, final int digits, final int count) {
    for (long n = 10 * prefix + (prefix == 0 ? 1 : 0); n < 10 * prefix + 10; ++n) {
      // Only suffixes ending in the appended digit are new.
      int total = count;
      for (long place = 1; place <= n; place *= 10) {
        final long suffix = n % (10 * place);
        if (suffix < place || !prime.isPrime(suffix)) {
          ++total;
        }
      }
      if (total == (target == DIGITS ? digits + 1 : target)) {
        terms.add(Z.valueOf(n));
      }
      if (total <= (target == DIGITS ? 8 : target)) {
        search(prime, terms, target, n, digits + 1, total);
      }
    }
  }

  private static List<Z> numbers(final int target) {
    // Every nine-digit block has at least 13 nonprime substrings, and a
    // shorter block of length r has at least r-3. Splitting into disjoint
    // blocks therefore excludes lengths >= 9 in the equal-to-digits case.
    if (target < DIGITS || target > 12) {
      throw new IllegalArgumentException();
    }
    final List<Z> terms = new ArrayList<>();
    search(new Fast(), terms, target, 0, 0, 0);
    Collections.sort(terms);
    return terms;
  }

  /**
   * Construct the sequence.
   * @param target number of nonprime substrings (0 to 12) or DIGITS
   */
  protected NonprimeSubstrings(final int target) {
    super(1, FINITE, numbers(target));
  }
}
