package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291158 Sequence of black numbers on the single zero (European) roulette wheel read counterclockwise.
 * @author Sean A. Irvine
 */
public class A291158 extends RouletteSequence {

  /** Construct the sequence. */
  public A291158() {
    super(false, false, Color.BLACK);
  }
}
