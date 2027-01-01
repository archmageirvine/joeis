package irvine.oeis.a368;

import irvine.oeis.partition.ConnectedIncidenceSequence;

/**
 * A368412 Number of non-isomorphic connected multiset partitions of weight n satisfying a strict version of the axiom of choice.
 * @author Gregory Morse
 */
public class A368412 extends ConnectedIncidenceSequence {

  /** Construct the sequence. */
  public A368412() {
    super(Type.MULTISETS, true);
  }
}
