package irvine.oeis.a255;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A255917 Triangular numbers n such that each decimal digit of n is equal to the difference of at least two other digits of n.
 * @author Gregory Morse
 */
public class A255917 extends FilterSequence {

  /** Construct the sequence. */
  public A255917() {
    super(1, new A000217(), n -> {
      final String s = n.toString();
      for (int i = 0; i < s.length(); ++i) {
        boolean found = false;
        for (int j = 0; j < s.length() && !found; ++j) {
          for (int k = j + 1; k < s.length(); ++k) {
            if (i != j && i != k && Math.abs(s.charAt(j) - s.charAt(k)) == s.charAt(i) - '0') {
              found = true;
              break;
            }
          }
        }
        if (!found) {
          return false;
        }
      }
      return true;
    });
  }
}
