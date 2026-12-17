package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291161 Sequence of black numbers on the double zero (American) roulette wheel read clockwise.
 * @author Sean A. Irvine
 */
public class A291161 extends RouletteSequence {

  /** Construct the sequence. */
  public A291161() {
    super(true, true, Color.BLACK);
  }
}
