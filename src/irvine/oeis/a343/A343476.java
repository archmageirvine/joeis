package irvine.oeis.a343;

import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A343476 Numbers k whose representations in factorial base include each of the digits from 0 to d-1 exactly once, where d = A084558(k) is the number of digits of k in factorial base.
 * @author Gregory Morse
 */
public class A343476 extends FactorialBaseRestrictedDigitsSequence {

  /** Construct the sequence. */
  public A343476() {
    super(1, true, A343476::isDistinctPrefix);
  }

  private static boolean isDistinctPrefix(final int[] digits, final int position) {
    final int d = digits[position];
    if (d >= digits.length) {
      return false;
    }
    for (int i = 0; i < position; ++i) {
      if (d == digits[i]) {
        return false;
      }
    }
    return true;
  }
}
