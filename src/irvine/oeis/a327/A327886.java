package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327886 Digits d in decimal expansion of n replaced with d-th digit of n (keeping the digits 0). If n does not have enough digits to index, the indexing resumes at the first digit of n as many times as necessary to find the substitution digit. Leading zeros are erased unless the result is 0.
 * @author Gregory Morse
 */
public class A327886 extends LambdaSequence {

  /** Construct the sequence. */
  public A327886() {
    super(0, n -> {
      final String s = Long.toString(n);
      final StringBuilder result = new StringBuilder(s.length());
      for (int k = 0; k < s.length(); ++k) {
        final int d = s.charAt(k) - '0';
        result.append(d == 0 ? '0' : s.charAt((d - 1) % s.length()));
      }
      return new Z(result);
    });
  }
}
