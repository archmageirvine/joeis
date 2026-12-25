package irvine.oeis.a362;

import irvine.math.z.Z;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A362358 Alternating sum of digits of the Fibonacci numbers, with a plus sign for the last digit.
 * @author Gregory Morse
 */
public class A362358 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A362358() {
    super(0, new A000045(), n -> {
      final String digits = n.toString();
      long sum = 0;
      int sign = 1;
      for (int j = digits.length() - 1; j >= 0; --j, sign = -sign) {
        sum += sign * (digits.charAt(j) - '0');
      }
      return Z.valueOf(sum);
    });
  }
}
