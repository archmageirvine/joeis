package irvine.oeis.a090;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087725;

/**
 * A090035 Number of configurations of the 4 X 2 variant of Sam Loyd's sliding block 15-puzzle that require a minimum of n moves to be reached, starting with the empty square in one of the corners.
 * @author Georg Fischer, Gregory Morse
 */
public class A090035 extends FiniteSequence {

  /** Construct the sequence. */
  public A090035() {
    super(A087725.distances(0, 4, 2));
  }
}
