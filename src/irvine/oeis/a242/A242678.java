package irvine.oeis.a242;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A242678 The number of ways that a score of n can be obtained using three darts on a standard dartboard.
 * @author Georg Fischer
 */
public class A242678 extends FiniteSequence {

  /** Construct the sequence. */
  public A242678() {
    super(3, FINITE, Dartboard.scores(3));
  }
}
