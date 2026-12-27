package irvine.oeis.a171;

import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A171132 The smallest exponent k such that the digit n appears at two adjacent places in the decimal representation of 2^k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A171132 extends FiniteSequence {

  private static int[] first(final int length) {
    final int[] result = new int[10];
    Arrays.fill(result, -1);
    int left = 10;
    if (length == 0) {
      result[0] = 0;
      --left;
    }
    // Keep digits in reverse order and test runs as the power is doubled.
    int[] digits = {1};
    int size = 1;
    for (int k = 0; left != 0; ++k) {
      int prev = -1;
      int run = 0;
      int carry = 0;
      for (int i = 0; i < size; ++i) {
        final int d = digits[i];
        run = prev == d ? run + 1 : 1;
        prev = d;
        if (result[d] < 0 && run >= (length == 0 ? d : length)) {
          result[d] = k;
          --left;
        }
        final int v = 2 * d + carry;
        digits[i] = v % 10;
        carry = v / 10;
      }
      if (carry != 0) {
        if (size == digits.length) {
          digits = Arrays.copyOf(digits, 2 * size);
        }
        digits[size++] = carry;
      }
    }
    return result;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param length run length, or zero to use the digit itself
   */
  protected A171132(final int offset, final int length) {
    super(offset, FINITE, first(length));
  }

  /** Construct the sequence. */
  public A171132() {
    this(1, 2);
  }
}
