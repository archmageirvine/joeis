package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371256 The run lengths transform of the ternary expansion of n corresponds to the run lengths transform of the binary expansion of a(n).
 * @author Gregory Morse
 */
public class A371256 extends LambdaSequence {

  /** Construct the sequence. */
  public A371256() {
    super(0, n -> {
      final String digits = Long.toString(n, 3);
      Z result = Z.ZERO;
      boolean one = false;
      char previous = '0';
      for (int i = 0; i < digits.length(); ++i) {
        final char d = digits.charAt(i);
        if (d != previous) {
          one = !one;
        }
        result = result.multiply2().add(one ? 1 : 0);
        previous = d;
      }
      return result;
    });
  }
}
