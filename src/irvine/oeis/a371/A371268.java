package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A371268 If the ternary expansion of n starts with a 1, replace 1's by 2's, 2's by 0's, 0's by 1's, if it starts with a 2, replace 2's by 1's, 1's by 0's, 0's by 2's.
 * @author Gregory Morse
 */
public class A371268 extends LambdaSequence {

  /** Construct the sequence. */
  public A371268() {
    super(0, n -> {
      final String s = Long.toString(n, 3);
      final int shift = s.charAt(0) - '0';
      final StringBuilder t = new StringBuilder(s.length());
      for (int k = 0; k < s.length(); ++k) {
        t.append((s.charAt(k) - '0' + shift) % 3);
      }
      return new Z(t, 3);
    });
  }
}
