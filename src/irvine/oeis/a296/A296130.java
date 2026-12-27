package irvine.oeis.a296;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterNumberSequence;

/**
 * A296130 Replace each digit of n with its complement to 9; this will reproduce all digits of n in a different order.
 * @author Gregory Morse
 */
public class A296130 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A296130() {
    super(1, 1, n -> {
      final int[] digits = ZUtils.digitCounts(n);
      for (int d = 0; d < 5; ++d) {
        if (digits[d] != digits[9 - d]) {
          return false;
        }
      }
      return true;
    });
  }
}
