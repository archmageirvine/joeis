package irvine.oeis.a319;

import irvine.oeis.PrependSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence;
import irvine.oeis.partition.ConnectedIncidenceSequence.Relation;

/**
 * A319566 Number of non-isomorphic connected T_0 set systems of weight n.
 * @author Gregory Morse
 */
public class A319566 extends PrependSequence {

  /** Construct the sequence. */
  public A319566() {
    super(0, new ConnectedIncidenceSequence(Relation.DISTINCT, Relation.DISTINCT).skip(1), 1);
  }
}
