package irvine.oeis.a089;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087725;

/**
 * A089474 Number of configurations of the sliding block 8-puzzle that require a minimum of n moves to be reached, starting with the empty square in the center.
 * @author Georg Fischer, Gregory Morse
 */
public class A089474 extends FiniteSequence {

  /** Construct the sequence. */
  public A089474() {
    super(A087725.distances(4, 3, 3));
  }
}
