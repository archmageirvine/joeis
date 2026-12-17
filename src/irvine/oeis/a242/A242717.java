package irvine.oeis.a242;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A242717 The number of ways that a score of n can be obtained using four darts on a standard dartboard.
 * @author Georg Fischer
 */
public class A242717 extends FiniteSequence {

  /** Construct the sequence. */
  public A242717() {
    super(4, FINITE, Dartboard.scores(4));
  }
}
