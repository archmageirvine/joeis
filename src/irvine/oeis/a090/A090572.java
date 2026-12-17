package irvine.oeis.a090;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087725;

/**
 * A090572 Number of configurations of the 3-dimensional 2 X 2 X 2 sliding cube puzzle that require a minimum of n moves to be reached.
 * @author Georg Fischer, Gregory Morse
 */
public class A090572 extends FiniteSequence {

  /** Construct the sequence. */
  public A090572() {
    super(A087725.distances(0, 2, 2, 2));
  }
}
