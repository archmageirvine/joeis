package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319622 Number of non-isomorphic connected weight-n antichains of distinct sets whose dual is also an antichain of (not necessarily distinct) sets.
 * @author Gregory Morse
 */
public class A319622 extends PrependSequence {

  /** Construct the sequence. */
  public A319622() {
    super(0, new ConnectedIncidenceSequence(Relation.ANTICHAIN, Relation.WEAK_ANTICHAIN).skip(1), 1);
  }
}
