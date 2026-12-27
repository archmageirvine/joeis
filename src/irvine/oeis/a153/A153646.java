package irvine.oeis.a153;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A153646 Sum of the letter values of the words of the Sator square: SATOR AREPO TENET OPERA ROTAS.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A153646 extends FiniteSequence {

  /** Construct the sequence. */
  public A153646() {
    super(1, FINITE, new Z[0]);
    for (final String word : "SATOR AREPO TENET OPERA ROTAS".split(" ")) {
      add(Z.valueOf(word.chars().map(c -> c - 'A' + 1).sum()));
    }
  }
}
