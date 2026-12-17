package irvine.oeis.a291;

import irvine.oeis.games.RouletteSequence;

/**
 * A291155 Sequence of red numbers on the single zero (European) roulette wheel read clockwise.
 * @author Sean A. Irvine
 */
public class A291155 extends RouletteSequence {

  /** Construct the sequence. */
  public A291155() {
    super(false, true, Color.RED);
  }
}
