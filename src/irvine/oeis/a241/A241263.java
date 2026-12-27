package irvine.oeis.a241;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A241263 Successive break values in reaching a maximum break of 147 in snooker.
 * @author Georg Fischer, Gregory Morse
 */
public class A241263 extends FiniteSequence {

  /** Construct the sequence. */
  public A241263() {
    super(1, FINITE, new Z[0]);
    int score = 0;
    for (int k = 0; k < 15; ++k) {
      add(Z.valueOf(++score));
      score += 7;
      add(Z.valueOf(score));
    }
    for (int k = 2; k <= 7; ++k) {
      score += k;
      add(Z.valueOf(score));
    }
  }
}
