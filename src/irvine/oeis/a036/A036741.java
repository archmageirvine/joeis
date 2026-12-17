package irvine.oeis.a036;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.Roman;

/**
 * A036741 Values increase, Roman numerals increase lexicographically.
 * @author Georg Fischer, Gregory Morse
 */
public class A036741 extends FiniteSequence {

  /** Construct the sequence. */
  public A036741() {
    super(1, FINITE, new Z[0]);
    String last = "";
    for (int k = 1; k < 4000; ++k) {
      final String s = Roman.roman(k);
      if (s.compareTo(last) > 0) {
        add(Z.valueOf(k));
        last = s;
      }
    }
  }
}
