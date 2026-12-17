package irvine.oeis.a351;

import irvine.oeis.games.EnglishPegSolitaire;

/**
 * A351286 a(n) is the number of boards in English Peg Solitaire after n moves from which the winning position can be reached.
 * @author Georg Fischer
 */
public class A351286 extends EnglishPegSolitaire {

  /** Construct the sequence. */
  public A351286() {
    super(Count.WINNING);
  }
}
