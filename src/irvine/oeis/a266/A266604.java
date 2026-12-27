package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.French;

/**
 * A266604 Integers whose writing includes only the vowel "e" (in French).
 * @author Georg Fischer, Gregory Morse
 */
public class A266604 extends FiniteSequence {

  /** Construct the sequence. */
  public A266604() {
    super(1, FINITE, new Z[0]);
    // Larger names include mille, million, etc.
    for (int n = 1; n < 1000; ++n) {
      if (!French.SINGLETON.toText(n).matches(".*[aiouy].*")) {
        add(Z.valueOf(n));
      }
    }
  }
}
