package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319625 Number of non-isomorphic connected weight-n antichains of distinct sets whose dual is also an antichain of distinct sets.
 * @author Gregory Morse
 */
public class A319625 extends PrependSequence {

  /** Construct the sequence. */
  public A319625() {
    super(0, new ConnectedIncidenceSequence(Relation.ANTICHAIN, Relation.ANTICHAIN).skip(1), 1);
  }
}
