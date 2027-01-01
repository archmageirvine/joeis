package irvine.oeis.a327;

import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;
import irvine.oeis.transform.EulerTransform;

/**
 * A327019 Number of non-isomorphic set-systems of weight n whose dual is a (strict) antichain.
 * @author Gregory Morse
 */
public class A327019 extends EulerTransform {

  /** Construct the sequence. */
  public A327019() {
    super(0, new ConnectedIncidenceSequence(Relation.DISTINCT, Relation.ANTICHAIN).skip(1), 1);
  }
}
