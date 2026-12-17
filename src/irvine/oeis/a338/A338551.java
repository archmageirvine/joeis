package irvine.oeis.a338;

import irvine.oeis.FiniteSequence;
import irvine.oeis.games.Dartboard;

/**
 * A338551 Number of ways to make a checkout score of n in darts.
 * @author Georg Fischer
 */
public class A338551 extends FiniteSequence {

  /** Construct the sequence. */
  public A338551() {
    super(1, FINITE, Dartboard.checkouts());
  }
}
