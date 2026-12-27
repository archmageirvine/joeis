package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305493 A binary encoding of the decimal representation of a number: for any number n &gt;= 0, consider its decimal representation and replace each 9 with "111111111" and each other digit d with a "0" followed by d "1"s and interpret the result as a binary string.
 * @author Gregory Morse
 */
public class A305493 extends LambdaSequence {

  /** Construct the sequence. */
  public A305493() {
    super(0, n -> {
      final String digits = Long.toString(n);
      final StringBuilder bits = new StringBuilder();
      for (int k = 0; k < digits.length(); ++k) {
        final int d = digits.charAt(k) - '0';
        if (d != 9) {
          bits.append('0');
        }
        bits.append("1".repeat(d));
      }
      return new Z(bits, 2);
    });
  }
}
