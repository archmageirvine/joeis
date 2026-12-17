package irvine.oeis.a244;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A244512 The angle of the center of each numbered sector of a standard competition dartboard.
 * @author Georg Fischer
 */
public class A244512 extends FiniteSequence {

  /** Construct the sequence. */
  public A244512() {
    super(1, FINITE, Dartboard.angles(false));
  }
}
