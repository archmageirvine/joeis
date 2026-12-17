package irvine.oeis.a350;

import irvine.oeis.games.EnglishPegSolitaire;

/**
 * A350998 a(n) is the number of boards in English Peg Solitaire, reached after n moves, for which no more moves are possible.
 * @author Georg Fischer
 */
public class A350998 extends EnglishPegSolitaire {

  /** Construct the sequence. */
  public A350998() {
    super(Count.TERMINAL);
  }
}
