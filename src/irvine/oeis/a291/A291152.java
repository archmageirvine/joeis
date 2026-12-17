package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291152 Sequence of numbers on the double-zero (American) roulette wheel, read counterclockwise.
 * @author Georg Fischer
 */
public class A291152 extends RouletteSequence {

  /** Construct the sequence. */
  public A291152() {
    super(true, false, Color.ALL);
  }
}
