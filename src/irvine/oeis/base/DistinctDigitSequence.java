package irvine.oeis.base;

import java.util.function.LongPredicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Positive numbers with distinct digits from a given set satisfying a predicate.
 * @author Gregory Morse
 */
public class DistinctDigitSequence extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param digits allowed digits in increasing order
   * @param accept selection predicate
   */
  public DistinctDigitSequence(final String digits, final LongPredicate accept) {
    super(1, FINITE, new Z[0]);
    for (int len = 1; len <= digits.length(); ++len) {
      search(digits, accept, len, 0, 0);
    }
  }

  private void search(final String digits, final LongPredicate accept, final int left, final long n, final int used) {
    if (left == 0) {
      if (accept.test(n)) {
        add(Z.valueOf(n));
      }
      return;
    }
    for (int k = 0; k < digits.length(); ++k) {
      final int d = digits.charAt(k) - '0';
      if ((used & (1 << d)) == 0 && (n != 0 || d != 0)) {
        search(digits, accept, left - 1, 10 * n + d, used | (1 << d));
      }
    }
  }
}
