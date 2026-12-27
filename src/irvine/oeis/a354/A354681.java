package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.French;

/**
 * A354681 Integers whose names in French contain no letter more than once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A354681 extends FiniteSequence {

  /** Construct the sequence. */
  public A354681() {
    super(1, FINITE, new int[0]);
    // Mille and all larger scale words contain a double l.
    for (int n = -999; n < 1000; ++n) {
      final String name = (n < 0 ? "moins" : "") + French.SINGLETON.toText(Math.abs(n));
      final String letters = name.replace(" ", "").replace("-", "");
      if (letters.chars().distinct().count() == letters.length()) {
        add(Z.valueOf(n));
      }
    }
  }
}
