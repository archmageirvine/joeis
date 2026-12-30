package irvine.oeis.a119;

import irvine.math.predicate.Predicates;

/**
 * A119263 A permutation of the positive integers made by (alternatingly) reversing the order of the squarefree positive integers within each run of squarefree integers and reversing the order of the nonsquarefree positive integers within each run of nonsquarefree integers.
 * @author Gregory Morse
 */
public class A119263 extends A119257 {

  /** Construct the sequence. */
  public A119263() {
    super(Predicates.SQUARE_FREE::is, true);
  }
}
