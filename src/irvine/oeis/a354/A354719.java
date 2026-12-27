package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354719 Replace each even digit in n with the digit to its left.
 * @author Gregory Morse
 */
public class A354719 extends LambdaSequence {

  /** Construct the sequence. */
  public A354719() {
    super(0, n -> {
      final char[] digits = Long.toString(n).toCharArray();
      final StringBuilder result = new StringBuilder(digits.length);
      for (int k = 0; k < digits.length; ++k) {
        result.append((digits[k] & 1) == 0 ? digits[(k + digits.length - 1) % digits.length] : digits[k]);
      }
      return new Z(result);
    });
  }
}
