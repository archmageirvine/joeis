package irvine.oeis.a112;

import irvine.oeis.games.EnglishPegSolitaire;

/**
 * A112738 On the standard 33-hole cross-shaped peg solitaire board, the number of distinct board positions after n jumps that can still be reduced to one peg at the center (starting with the center vacant).
 * @author Georg Fischer
 */
public class A112738 extends EnglishPegSolitaire {

  /** Construct the sequence. */
  public A112738() {
    super(Count.WINNING_CLASSES);
  }
}
