package irvine.oeis.a327;

import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;
import irvine.oeis.transform.EulerTransform;

/**
 * A327018 Number of non-isomorphic set-systems of weight n whose dual is a weak antichain.
 * @author Gregory Morse
 */
public class A327018 extends EulerTransform {

  /** Construct the sequence. */
  public A327018() {
    super(0, new ConnectedIncidenceSequence(Relation.DISTINCT, Relation.WEAK_ANTICHAIN).skip(1), 1);
  }
}
