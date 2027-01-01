package irvine.oeis.a368;

import irvine.oeis.partition.ConnectedIncidenceSequence;

/**
 * A368409 Number of non-isomorphic connected set-systems of weight n contradicting a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368409 extends ConnectedIncidenceSequence {

  /** Construct the sequence. */
  public A368409() {
    super(Type.SETS, false);
  }
}
