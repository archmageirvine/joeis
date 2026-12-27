package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A095948 Positions of vowels in English alphabet.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A095948 extends FiniteSequence {

  /** Construct the sequence. */
  public A095948() {
    super(1, FINITE, new Z[0]);
    for (final char c : "aeiou".toCharArray()) {
      add(Z.valueOf(c - 'a' + 1));
    }
  }
}
