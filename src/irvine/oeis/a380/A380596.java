package irvine.oeis.a380;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A380596 Numbers with embedded palindromes as proper substrings of the term.
 * @author Gregory Morse
 */
public class A380596 extends FilterSequence {

  /** Construct the sequence. */
  public A380596() {
    super(1, new A000027(), n -> {
      final String s = n.toString();
      for (int k = 1; k < s.length(); ++k) {
        if ((s.length() > 2 && s.charAt(k) == s.charAt(k - 1)) || (s.length() > 3 && k >= 2 && s.charAt(k) == s.charAt(k - 2))) {
          return true;
        }
      }
      return false;
    });
  }
}
