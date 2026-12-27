package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.Arrays;

/**
 * A113585 Numbers formed by arranging the digits of n in increasing order concatenated with arranging the digits in decreasing order.
 * @author Gregory Morse
 */
public class A113585 extends LambdaSequence {

  /** Construct the sequence. */
  public A113585() {
    super(1, n -> {
      final char[] digits = Long.toString(n).toCharArray();
      Arrays.sort(digits);
      final StringBuilder result = new StringBuilder(new String(digits));
      for (int k = digits.length - 1; k >= 0; --k) {
        result.append(digits[k]);
      }
      return new Z(result);
    });
  }
}
