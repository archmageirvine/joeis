package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319784 Number of non-isomorphic intersecting T_0 set systems of weight n.
 * @author Gregory Morse
 */
public class A319784 extends PrependSequence {

  /** Construct the sequence. */
  public A319784() {
    super(0, new ConnectedIncidenceSequence(Relation.DISTINCT_INTERSECTING, Relation.DISTINCT).skip(1), 1);
  }
}
