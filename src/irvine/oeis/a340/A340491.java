package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A340491 Number of n-digit numbers x such that rev(x^2) = rev(x)^2 and x does not contain any zero digits, where rev(x) is the digit reversal of x.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A340491 extends FiniteSequence {

  /** Construct the sequence. */
  public A340491() {
    super(1, FINITE, new int[0]);
    // A square of length 2n would require floor((d+t)^2/10) = d^2 mod 10
    // for a leading digit d and 0 <= t < 1, impossible for d >= 3.
    // With length 2n-1, reversing the raw convolution must preserve its value:
    // any carry strictly decreases the reversed value. Thus there are no carries.
    // Each digit is <= 3, and the central coefficient is >= n.
    for (int n = 1; n <= 9; ++n) {
      add(Z.valueOf(count(new int[n], 0)));
    }
  }

  private static int count(final int[] digits, final int k) {
    if (k == digits.length) {
      for (int i = 0; i < 2 * k - 1; ++i) {
        int sum = 0;
        for (int j = Math.max(0, i - k + 1); j <= Math.min(i, k - 1); ++j) {
          sum += digits[j] * digits[i - j];
        }
        if (sum >= 10) {
          return 0;
        }
      }
      return 1;
    }
    int total = 0;
    for (int d = 1; d <= 3; ++d) {
      digits[k] = d;
      total += count(digits, k + 1);
    }
    return total;
  }
}
