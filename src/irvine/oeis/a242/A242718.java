package irvine.oeis.a242;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A242718 The number of ways that a score of n can be obtained using one dart on a standard dartboard.
 * @author Georg Fischer
 */
public class A242718 extends FiniteSequence {

  /** Construct the sequence. */
  public A242718() {
    super(1, FINITE, Dartboard.scores(1));
  }
}
