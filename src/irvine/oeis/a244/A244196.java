package irvine.oeis.a244;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A244196 Cumulative angle at the center of successive numbered sectors of a standard competition dartboard, with numbers traversed in order.
 * @author Georg Fischer
 */
public class A244196 extends FiniteSequence {

  /** Construct the sequence. */
  public A244196() {
    super(1, FINITE, Dartboard.angles(true));
  }
}
