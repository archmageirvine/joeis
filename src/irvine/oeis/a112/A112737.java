package irvine.oeis.a112;

import irvine.oeis.games.EnglishPegSolitaire;

/**
 * A112737 On the standard 33-hole cross-shaped peg solitaire board, the number of distinct board positions after n jumps (starting with the center vacant).
 * @author Georg Fischer
 */
public class A112737 extends EnglishPegSolitaire {

  /** Construct the sequence. */
  public A112737() {
    super(Count.CLASSES);
  }
}
