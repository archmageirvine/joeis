package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291159 Sequence of red numbers on the double zero (American) roulette wheel read clockwise.
 * @author Sean A. Irvine
 */
public class A291159 extends RouletteSequence {

  /** Construct the sequence. */
  public A291159() {
    super(true, true, Color.RED);
  }
}
