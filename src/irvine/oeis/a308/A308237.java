package irvine.oeis.a308;

import irvine.oeis.FilterNumberSequence;

/**
 * A308237 Numbers m not ending with 0 that contain a digit, other than the leftmost digit, that can be removed such that the resulting number d divides m.
 * @author Gregory Morse
 */
public class A308237 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A308237() {
    super(1, 1, n -> {
      if (n % 10 == 0) {
        return false;
      }
      final String s = Long.toString(n);
      for (int k = 1; k < s.length(); ++k) {
        final long d = Long.parseLong(s.substring(0, k) + s.substring(k + 1));
        if (n % d == 0) {
          return true;
        }
      }
      return false;
    });
  }
}
