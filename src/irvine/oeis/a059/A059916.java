package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A059916 Nonnegative integers that when written out in full in English have no repeated letter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A059916 extends FiniteSequence {

  /** Construct the sequence. */
  public A059916() {
    super(1, FINITE, new Z[0]);
    // Larger numbers use "hundred", "million", "billion", etc., each with repeated letters.
    for (int k = 0; k < 100; ++k) {
      for (int j = 0; j < 100; ++j) {
        final int n = 1000 * k + j;
        final String s = English.SINGLETON.toRawText(n);
        if (s.chars().distinct().count() == s.length()) {
          add(Z.valueOf(n));
        }
      }
    }
  }
}
