package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291157 Sequence of black numbers on the single zero (European) roulette wheel read clockwise.
 * @author Sean A. Irvine
 */
public class A291157 extends RouletteSequence {

  /** Construct the sequence. */
  public A291157() {
    super(false, true, Color.BLACK);
  }
}
