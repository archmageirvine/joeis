package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291151 Sequence of numbers on the single-zero (European) roulette wheel, read counterclockwise.
 * @author Georg Fischer
 */
public class A291151 extends RouletteSequence {

  /** Construct the sequence. */
  public A291151() {
    super(false, false, Color.ALL);
  }
}
