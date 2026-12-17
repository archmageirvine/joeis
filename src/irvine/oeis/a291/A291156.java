package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291156 Sequence of red numbers on the single zero (European) roulette wheel read counterclockwise.
 * @author Sean A. Irvine
 */
public class A291156 extends RouletteSequence {

  /** Construct the sequence. */
  public A291156() {
    super(false, false, Color.RED);
  }
}
