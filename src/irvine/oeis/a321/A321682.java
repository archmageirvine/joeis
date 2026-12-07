package irvine.oeis.a321;

import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A321682 Numbers with distinct digits in factorial base.
 * @author Gregory Morse
 */
public class A321682 extends FactorialBaseRestrictedDigitsSequence {

  /** Construct the sequence. */
  public A321682() {
    super(1, true, A321682::distinctPrefix);
  }

  private static boolean distinctPrefix(final int[] digits, final int position) {
    for (int k = 0; k < position; ++k) {
      if (digits[k] == digits[position]) {
        return false;
      }
    }
    // With r places left, the remaining digits must come from 0..r.
    final int r = digits.length - 1 - position;
    int used = 0;
    for (int k = 0; k <= position; ++k) {
      if (digits[k] <= r && ++used > 1) {
        return false;
      }
    }
    return true;
  }
}
