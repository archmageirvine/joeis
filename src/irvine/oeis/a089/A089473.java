package irvine.oeis.a089;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087725;

/**
 * A089473 Number of configurations of the sliding block 8-puzzle that require a minimum of n moves to be reached, starting with the empty square in one of the corners.
 * @author Georg Fischer, Gregory Morse
 */
public class A089473 extends FiniteSequence {

  /** Construct the sequence. */
  public A089473() {
    super(A087725.distances(0, 3, 3));
  }
}
