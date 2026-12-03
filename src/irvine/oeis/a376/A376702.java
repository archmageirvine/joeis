package irvine.oeis.a376;

import irvine.oeis.transform.FactorialBaseRestrictedDigitsSequence;

/**
 * A376702 Numbers k whose nonzero digits are strictly decreasing when written in factoradic.
 * @author Gregory Morse
 */
public class A376702 extends FactorialBaseRestrictedDigitsSequence {

  /** Construct the sequence. */
  public A376702() {
    super(1, false, A376702::decreasingPrefix);
  }

  private static boolean decreasingPrefix(final int[] digits, final int position) {
    if (digits[position] != 0) {
      for (int k = position - 1; k >= 0; --k) {
        if (digits[k] > 0) {
          return digits[position] < digits[k];
        }
      }
    }
    return true;
  }
}
