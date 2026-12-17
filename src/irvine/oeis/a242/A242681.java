package irvine.oeis.a242;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A242681 The number of ways that a score of n can be obtained using two darts on a standard dartboard.
 * @author Georg Fischer
 */
public class A242681 extends FiniteSequence {

  /** Construct the sequence. */
  public A242681() {
    super(2, FINITE, Dartboard.scores(2));
  }
}
