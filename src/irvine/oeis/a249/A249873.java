package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A249873 In decimal representation: replace each even positioned digit with the digit sum of its double.
 * @author Gregory Morse
 */
public class A249873 extends LambdaSequence {

  /** Construct the sequence. */
  public A249873() {
    super(0, n -> {
      final String s = Long.toString(n);
      final StringBuilder result = new StringBuilder(s.length());
      for (int k = 0; k < s.length(); ++k) {
        final int d = s.charAt(k) - '0';
        result.append(((s.length() - k) & 1) == 0 ? 2 * d % 10 + 2 * d / 10 : d);
      }
      return new Z(result);
    });
  }
}
