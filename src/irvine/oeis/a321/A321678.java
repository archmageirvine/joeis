package irvine.oeis.a321;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;
import irvine.oeis.transform.EulerTransform;

/**
 * A321678 Number of non-isomorphic weight-n strict antichains of sets with no singletons.
 * @author Gregory Morse
 */
public class A321678 extends EulerTransform {

  /** Construct the sequence. */
  public A321678() {
    // In a strict antichain, a singleton is necessarily an isolated component.
    super(0, new PrependSequence(1, new ConnectedIncidenceSequence(Relation.ANTICHAIN, Relation.ANY).skip(2), 0), 1);
  }
}
