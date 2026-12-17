package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291160 Sequence of red numbers on the double zero (American) roulette wheel read counterclockwise.
 * @author Sean A. Irvine
 */
public class A291160 extends RouletteSequence {

  /** Construct the sequence. */
  public A291160() {
    super(true, false, Color.RED);
  }
}
