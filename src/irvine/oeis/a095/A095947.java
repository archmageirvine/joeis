package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A095947 Numbers whose name in English contains only the vowel "e".
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095947 extends FiniteSequence {

  /** Construct the sequence. */
  public A095947() {
    super(1, FINITE, new Z[0]);
    // "hundred", "thousand", and all higher scale names contain other vowels.
    for (int k = 1; k < 100; ++k) {
      if (!English.SINGLETON.toText(k).matches(".*[aiou].*")) {
        add(Z.valueOf(k));
      }
    }
  }
}
