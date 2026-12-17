package irvine.oeis.a089;

import irvine.oeis.FiniteSequence;
import irvine.oeis.a087.A087725;

/**
 * A089483 Number of configurations of the sliding block 8-puzzle that require a minimum of n moves to be reached, starting with the empty square at mid-side.
 * @author Georg Fischer, Gregory Morse
 */
public class A089483 extends FiniteSequence {

  /** Construct the sequence. */
  public A089483() {
    super(A087725.distances(1, 3, 3));
  }
}
