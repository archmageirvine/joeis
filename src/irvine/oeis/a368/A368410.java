package irvine.oeis.a368;

import irvine.oeis.partition.ConnectedIncidenceSequence;

/**
 * A368410 Number of non-isomorphic connected set-systems of weight n satisfying a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368410 extends ConnectedIncidenceSequence {

  /** Construct the sequence. */
  public A368410() {
    super(Type.SETS, true);
  }
}
