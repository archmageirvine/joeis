package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291162 Sequence of black numbers on the double zero (American) roulette wheel read counterclockwise.
 * @author Sean A. Irvine
 */
public class A291162 extends RouletteSequence {

  /** Construct the sequence. */
  public A291162() {
    super(true, false, Color.BLACK);
  }
}
