package irvine.oeis.a319;

import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;
import irvine.oeis.transform.EulerTransform;

/**
 * A319632 Number of non-isomorphic weight-n antichains of (not necessarily distinct) sets whose dual is also an antichain of (not necessarily distinct) sets.
 * @author Gregory Morse
 */
public class A319632 extends EulerTransform {

  /** Construct the sequence. */
  public A319632() {
    super(0, new ConnectedIncidenceSequence(Relation.WEAK_ANTICHAIN, Relation.WEAK_ANTICHAIN).skip(1), 1);
  }
}
