package irvine.oeis.a125;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A125134 "Brazilian" numbers ("les nombres br\u00e9siliens" in French): numbers n such that there is a natural number b with 1 &lt; b &lt; n-1 such that the representation of n in base b has all equal digits.
 * @author Sean A. Irvine
 */
public class A125134 extends FilterNumberSequence {

  /**
   * Count the Brazilian representations of n.
   * @param n positive integer
   * @return number of admissible bases
   */
  public static int representations(final long n) {
    int count = 0;
    for (long k = 2; k <= n / k; ++k) {
      // Two digits k in base n/k - 1; k = 1 would give the excluded base n - 1.
      if (n % k == 0 && n / k > k + 1) {
        ++count;
      }
      // Three or more digits in base k.
      if (n % k != 0 && Predicates.REPDIGIT.is(k, n)) {
        ++count;
      }
    }
    return count;
  }

  /** Construct the sequence. */
  public A125134() {
    super(1, k -> representations(k) > 0);
  }
}
