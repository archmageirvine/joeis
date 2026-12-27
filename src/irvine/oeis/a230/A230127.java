package irvine.oeis.a230;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A230127 Number of binary strings of length n avoiding "squares" (that is, repeated blocks of the form xx) with |x| &gt; 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A230127 extends FiniteSequence {

  private static boolean squareSuffix(final String s) {
    final int n = s.length();
    for (int k = 2; 2 * k <= n; ++k) {
      if (s.regionMatches(n - 2 * k, s, n - k, k)) {
        return true;
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A230127() {
    super(0, FINITE, new Z[0]);
    List<String> words = Collections.singletonList("");
    // Retain the published zero padding after the word set becomes empty.
    for (int n = 0; n <= 81; ++n) {
      add(Z.valueOf(words.size()));
      final List<String> next = new ArrayList<>();
      for (final String word : words) {
        for (char c = '0'; c <= '1'; ++c) {
          final String s = word + c;
          if (!squareSuffix(s)) {
            next.add(s);
          }
        }
      }
      words = next;
    }
  }
}
