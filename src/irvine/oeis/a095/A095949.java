package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A095949 Position of consonants in English alphabet.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095949 extends FiniteSequence {

  /** Construct the sequence. */
  public A095949() {
    super(1, FINITE, new Z[0]);
    final A095948 vowels = new A095948();
    Z vowel = vowels.next();
    for (int k = 1; k <= 26; ++k) {
      final Z pos = Z.valueOf(k);
      if (pos.equals(vowel)) {
        vowel = vowels.next();
      } else {
        add(pos);
      }
    }
  }
}
