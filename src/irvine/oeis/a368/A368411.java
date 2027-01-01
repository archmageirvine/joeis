package irvine.oeis.a368;

import irvine.oeis.partition.ConnectedIncidenceSequence;

/**
 * A368411 Number of non-isomorphic connected multiset partitions of weight n contradicting a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368411 extends ConnectedIncidenceSequence {

  /** Construct the sequence. */
  public A368411() {
    super(Type.MULTISETS, false);
  }
}
