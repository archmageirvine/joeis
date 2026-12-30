package irvine.oeis.a206;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A206925 Number of contiguous palindromic bit patterns in the binary representation of n.
 * @author Gregory Morse
 */
public class A206925 extends LambdaSequence {

  static Z count(final Z n) {
    final String s = n.toString(2);
    long total = 0;
    for (int c = 0; c < 2 * s.length() - 1; ++c) {
      for (int i = c / 2, j = c - i; i >= 0 && j < s.length() && s.charAt(i) == s.charAt(j); --i, ++j) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  /** Construct the sequence. */
  public A206925() {
    super(1, n -> count(Z.valueOf(n)));
  }
}
